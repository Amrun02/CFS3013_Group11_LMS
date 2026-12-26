import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private static class ListNode {
        Book data;
        ListNode next;
        ListNode(Book data) { this.data = data; }
    }

    // BST is keyed by ISBN: smaller goes left, larger goes right
    private static class BSTNode {
        Book data;
        BSTNode left, right;
        BSTNode(Book data) { this.data = data; }
    }

    private ListNode head;
    private BSTNode root;

    // Add to BOTH Linked List and BST
    public boolean addBook(Book book) {
        // Validate first, so neither structure is changed by bad input
        if (book == null || book.getIsbn() == null || book.getIsbn().trim().isEmpty()) {
            return false;
        }
        if (searchByIsbnBST(book.getIsbn()) != null) {
            return false; // duplicate ISBN
        }
        addToList(book);
        root = insert(root, book);
        return true;
    }

    private void addToList(Book book) {
        ListNode node = new ListNode(book);
        if (head == null) {
            head = node;
            return;
        }
        ListNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = node;
    }

    private BSTNode insert(BSTNode node, Book book) {
        if (node == null) {
            return new BSTNode(book);
        }
        if (book.getIsbn().compareTo(node.data.getIsbn()) < 0) {
            node.left = insert(node.left, book);
        } else {
            node.right = insert(node.right, book);
        }
        return node;
    }

    public Book searchByIsbnBST(String isbn) {
        if (isbn == null) {
            return null;
        }
        BSTNode current = root;
        while (current != null) {
            int result = isbn.compareTo(current.data.getIsbn());
            if (result == 0) {
                return current.data;
            }
            current = result < 0 ? current.left : current.right;
        }
        return null;
    }

    // Remove from BOTH Linked List and BST
    public boolean removeBook(String isbn) {
        if (searchByIsbnBST(isbn) == null) {
            return false; // not found, empty library or null input
        }
        removeFromList(isbn);
        root = delete(root, isbn);
        return true;
    }

    private void removeFromList(String isbn) {
        if (head.data.getIsbn().equals(isbn)) {
            head = head.next;
            return;
        }
        ListNode current = head;
        while (!current.next.data.getIsbn().equals(isbn)) {
            current = current.next;
        }
        current.next = current.next.next;
    }

    private BSTNode delete(BSTNode node, String isbn) {
        int result = isbn.compareTo(node.data.getIsbn());
        if (result < 0) {
            node.left = delete(node.left, isbn);
        } else if (result > 0) {
            node.right = delete(node.right, isbn);
        } else {
            // Cases 1 and 2: no child or one child
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            // Case 3: two children, so copy up the successor
            BSTNode successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            node.data = successor.data;
            node.right = delete(node.right, successor.data.getIsbn());
        }
        return node;
    }

    public void displayAllBooks() {
        if (head == null) {
            System.out.println("No books in the library.");
            return;
        }
        for (ListNode current = head; current != null; current = current.next) {
            System.out.println(current.data);
        }
    }

    // Snapshot list for Sorting / Binary Search (Member 3)
    public List<Book> getAllBooksList() {
        List<Book> list = new ArrayList<>();
        for (ListNode current = head; current != null; current = current.next) {
            list.add(current.data);
        }
        return list;
    }
}