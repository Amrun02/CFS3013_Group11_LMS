import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryManager inventory = new InventoryManager();
        RecommendationEngine recommender = new RecommendationEngine(inventory);
        BorrowingManager borrowing = new BorrowingManager(inventory, recommender);
        SearchSortManager searchSort = new SearchSortManager();

        seedSampleBooks(inventory, recommender);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Search Book (BST)");
            System.out.println("5. Request to Borrow Book (Enqueue)");
            System.out.println("6. Process Next Borrow Request (Dequeue)");
            System.out.println("7. Display Pending Requests");
            System.out.println("8. Return Book");
            System.out.println("9. Sort & Binary Search Books");
            System.out.println("10. Get Book Recommendations (Graph BFS/DFS)");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            String rawChoice = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(rawChoice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine().trim();
                    System.out.print("Title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Author: ");
                    String author = scanner.nextLine().trim();
                    System.out.print("Category: ");
                    String category = scanner.nextLine().trim();

                    Book book = new Book(isbn, title, author, category);
                    if (inventory.addBook(book)) {
                        recommender.addBookNode(book);
                        System.out.println("Book added and synced.");
                    } else {
                        System.out.println("Failed to add book (duplicate ISBN or invalid data).");
                    }
                }
                case 2 -> {
                    System.out.print("Enter ISBN to remove: ");
                    String isbn = scanner.nextLine().trim();
                    if (inventory.removeBook(isbn)) {
                        System.out.println("Book removed from Linked List and BST.");
                    } else {
                        System.out.println("Book not found.");
                    }
                }
                case 3 -> inventory.displayAllBooks();
                case 4 -> {
                    System.out.print("Enter ISBN to search (BST): ");
                    String isbn = scanner.nextLine().trim();
                    Book found = inventory.searchByIsbnBST(isbn);
                    System.out.println(found != null ? found : "Book not found in BST.");
                }
                case 5 -> {
                    System.out.print("User ID: ");
                    String userId = scanner.nextLine().trim();
                    System.out.print("ISBN: ");
                    String isbn = scanner.nextLine().trim();
                    borrowing.enqueueRequest(userId, isbn);
                }
                case 6 -> borrowing.processNextRequest();
                case 7 -> borrowing.displayPendingRequests();
                case 8 -> {
                    System.out.print("Enter ISBN to return: ");
                    String isbn = scanner.nextLine().trim();
                    borrowing.returnBook(isbn);
                }
                case 9 -> {
                    List<Book> snapshot = inventory.getAllBooksList();
                    if (snapshot.isEmpty()) {
                        System.out.println("No books available to sort.");
                        break;
                    }
                    System.out.println("1. Merge Sort + Binary Search | 2. Quick Sort + Binary Search");
                    System.out.print("Choose sort: ");
                    String sortChoice = scanner.nextLine().trim();
                    if ("2".equals(sortChoice)) {
                        searchSort.sortAlgorithmTwo(snapshot);
                    } else {
                        searchSort.sortAlgorithmOne(snapshot);
                    }
                    snapshot.forEach(System.out::println);

                    System.out.print("Enter target ISBN for Binary Search: ");
                    String target = scanner.nextLine().trim();
                    Book result = searchSort.binarySearchByIsbn(snapshot, target);
                    System.out.println(result != null ? "Found: " + result : "Not found via Binary Search.");
                }
                case 10 -> {
                    System.out.print("Enter User ID: ");
                    String userId = scanner.nextLine().trim();
                    List<Book> recs = recommender.getRecommendations(userId);
                    if (recs.isEmpty()) {
                        System.out.println("No recommendations available for " + userId);
                    } else {
                        System.out.println("=== Recommendations ===");
                        recs.forEach(System.out::println);
                    }
                }
                case 0 -> {
                    running = false;
                    System.out.println("Exiting LMS.");
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static void seedSampleBooks(InventoryManager inventory, RecommendationEngine recommender) {
        Book[] samples = {
            new Book("978-0-12", "Data Structures in Java", "Mark Weiss", "Computer Science"),
            new Book("978-0-31", "Clean Code", "Robert C. Martin", "Software Engineering"),
            new Book("978-0-55", "Introduction to Algorithms", "CLRS", "Computer Science"),
            new Book("978-0-74", "Design Patterns", "Gamma et al.", "Software Engineering"),
            new Book("978-0-88", "Dune", "Frank Herbert", "Fiction")
        };
        for (Book b : samples) {
            if (inventory.addBook(b)) {
                recommender.addBookNode(b);
            }
        }
    }
}
