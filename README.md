# CSF3013 Group Project — Member 4 Guide
**Module:** Book Recommendation Engine (`RecommendationEngine.java`)  
**Core Data Structure & Algorithm:** Graph (Adjacency List) + BFS or DFS Traversal

---

## 1. Overview
You are responsible for implementing the **Book Recommendation Engine** (Section 3.4 of the assignment brief) and coordinating the final system architecture documentation and deliverable packaging. Your module models relationships between **users**, **books**, and **categories** as a graph and uses **Breadth-First Search (BFS)** or **Depth-First Search (DFS)** to recommend unread books based on a user's borrowing history.

> **Important Assignment Rule:** Recommendations must be generated dynamically through graph traversal. A hardcoded or manually prepared list of recommendations does **not** meet the requirement.

---

## 2. Coding Responsibilities (`RecommendationEngine.java`)

### Required Graph Design
- **Vertices:** Represent three entity types using prefixed IDs to prevent collisions:
  - Users: `"U:" + userId` (e.g., `"U:S78540"`)
  - Books: `"B:" + isbn` (e.g., `"B:978-0134685991"`)
  - Categories: `"C:" + category` (e.g., `"C:Computer Science"`)
- **Edges (Undirected):**
  - **Book ↔ Category:** Added when a book is inserted into the library (`addBookNode`).
  - **User ↔ Book:** Added when a user borrows a book (`recordBorrow`).
- **Representation:** Adjacency list using `Map<String, List<String>> adjacencyList`.

### Required Methods to Implement
These method signatures match the group's shared blueprint (`Book.java` and `Main.java`). **Do not rename them** without informing the group:

1. `public void addBookNode(Book book)`
   - Creates vertices for `"B:" + book.getIsbn()` and `"C:" + book.getCategory()`.
   - Adds an undirected edge between them (avoid duplicate edges).
2. `public void recordBorrow(String userId, Book book)`
   - Creates a vertex for `"U:" + userId` if it does not exist.
   - Adds an undirected edge between `"U:" + userId` and `"B:" + book.getIsbn()`.
   - Ensures the book-to-category edge also exists.
3. `public List<Book> getRecommendations(String userId)`
   - Starts a **BFS** (using a `Queue`) or **DFS** (using a `Stack` or recursion) from `"U:" + userId`.
   - Tracks visited vertices using a `Set<String>` to prevent infinite loops.
   - Collects book vertices (`"B:"` prefix) reached through shared categories or similar users, **excluding** books the user has already directly borrowed.
   - Converts each ISBN back to a `Book` object using `inventory.searchByIsbnBST(isbn)` and returns the list.

### Edge Cases to Handle
- User does not exist in the graph yet (has no borrowing history) → return an empty list with a clear message.
- Duplicate edges when a book or borrow record is added twice → ignore or prevent duplicates.
- User has already borrowed all books in their category → return an empty list gracefully.
- Deleted books (still referenced in the graph) → check `if (book != null)` when calling `inventory.searchByIsbnBST(isbn)`.

---

## 3. Report & Submission Responsibilities

In addition to coding `RecommendationEngine.java`, complete the following sections in the group report:

- **Section 3.1 (System Architecture):** Insert the system architecture / class diagram showing how `Main.java` connects `InventoryManager`, `BorrowingManager`, `SearchSortManager`, and `RecommendationEngine`.
- **Section 3.3 (Data Structure Design — Graph):** Define what vertices and edges represent and explain why an adjacency list is suitable (space efficiency for sparse graphs).
- **Section 4.1 (Pseudocode / Flowchart):** Provide pseudocode or a flowchart for your BFS or DFS recommendation algorithm.
- **Section 4.3 (Time Complexity — Big-O):** Analyze your graph traversal complexity ($O(V + E)$ for adjacency list BFS/DFS).
- **Section 6 (Testing & Results):** Add test cases showing:
  - Normal case: A user borrows a book and receives related unread recommendations.
  - Boundary case: A new user with zero borrowing history.
  - Invalid/edge case: Requesting recommendations for an unknown user ID.
- **Section 7 (Conclusion) & Final Packaging:**
  - Summarize project achievements, limitations, and future improvements.
  - Export the final report as `CSF3013_Group[number]_LMS_Report.pdf`.
  - Zip all `.java` source files as `CSF3013_Group[number]_LMS_SourceCode.zip`.

---

## 4. Local Testing Checklist

Before pushing your code to GitHub, add a temporary `main()` method (or use `Main.java`) to verify:
1. Adding 5–6 sample books across at least 2 categories (`addBookNode`).
2. Recording 2–3 borrows for a test user (`recordBorrow`).
3. Calling `getRecommendations(userId)` and confirming:
   - Already-borrowed books are **not** recommended.
   - Other books in the same category **are** recommended.
   - An unknown user returns an empty list without crashing.
4. Remove any temporary `main()` method before opening your Pull Request.

---

## 5. GitHub Workflow (Quick Reminder)

```bash
# 1. Pull latest main and switch to your branch
git checkout main
git pull origin main
git checkout -b member4-recommender

# 2. Commit and push your changes
git add RecommendationEngine.java
git commit -m "Implement graph adjacency list and BFS/DFS recommendations"
git push -u origin member4-recommender
```

Once pushed, open a **Pull Request** on GitHub (`base: main` ← `compare: member4-recommender`) for review before merging.