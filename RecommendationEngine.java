import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class RecommendationEngine {

    // Adjacency list representing users ("U:"), books ("B:"), and categories ("C:")
    private Map<String, List<String>> adjacencyList = new HashMap<>();
    private InventoryManager inventory;

    public RecommendationEngine(InventoryManager inventory) {
        this.inventory = inventory;
    }

    // Helper method to add an undirected edge without creating duplicates
    private void addEdge(String v1, String v2) {
        adjacencyList.putIfAbsent(v1, new ArrayList<>());
        adjacencyList.putIfAbsent(v2, new ArrayList<>());

        if (!adjacencyList.get(v1).contains(v2)) {
            adjacencyList.get(v1).add(v2);
        }
        if (!adjacencyList.get(v2).contains(v1)) {
            adjacencyList.get(v2).add(v1);
        }
    }

    // Connect a book to its category when added
    public void addBookNode(Book book) {
        if (book == null || book.getIsbn() == null || book.getCategory() == null) {
            return;
        }
        String bookNode = "B:" + book.getIsbn().trim();
        String categoryNode = "C:" + book.getCategory().trim();
        addEdge(bookNode, categoryNode);
    }

    // Connect a user to a book they borrowed
    public void recordBorrow(String userId, Book book) {
        if (userId == null || userId.trim().isEmpty() || book == null || book.getIsbn() == null) {
            return;
        }
        String userNode = "U:" + userId.trim();
        String bookNode = "B:" + book.getIsbn().trim();

        // Ensure the book is also linked to its category
        addBookNode(book);
        addEdge(userNode, bookNode);
    }

    // Traverse graph using BFS to suggest unread books
    public List<Book> getRecommendations(String userId) {
        List<Book> suggestions = new ArrayList<>();

        if (userId == null || userId.trim().isEmpty()) {
            return suggestions;
        }

        String startUserNode = "U:" + userId.trim();
        if (!adjacencyList.containsKey(startUserNode)) {
            return suggestions; // User has no borrowing history yet
        }

        // Track books already directly borrowed by this user
        Set<String> alreadyBorrowed = new HashSet<>(adjacencyList.get(startUserNode));

        // Standard BFS setup
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(startUserNode);
        visited.add(startUserNode);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            // If it's a book node that the user hasn't borrowed yet, look it up and suggest it
            if (current.startsWith("B:") && !alreadyBorrowed.contains(current)) {
                String isbn = current.substring(2);
                Book book = inventory.searchByIsbnBST(isbn);
                if (book != null) {
                    suggestions.add(book);
                }
            }

            // Explore all unvisited neighbors
            for (String neighbor : adjacencyList.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }

        return suggestions;
    }

    // Optional helper for testing/demo: print the graph connections
    public void displayGraph() {
        for (Map.Entry<String, List<String>> entry : adjacencyList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}