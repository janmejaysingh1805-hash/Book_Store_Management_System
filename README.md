# Book Management System

A console-based Java application for managing book records using in-memory data structures (`HashMap` and `Stack`).

## Features
- **Add Book:** Create a new book entry with ID, name, author, and price.
- **Search Book:** Quickly retrieve book details using its unique Book ID (`O(1)` average lookup via `HashMap`).
- **Update Book:** Modify the name, author, and price of an existing book.
- **Delete Book:** Remove a book record by its ID.
- **View All Books:** Display all books currently stored in the system.
- **View Last Added Book:** Check the most recently added book using a LIFO `Stack` (`peek()`).

## Technologies & Concepts Used
- **Language:** Java (JDK 21)
- **Data Structures:** `HashMap` (for CRUD operations) and `Stack` (for tracking recently added books)
- **OOP Principles:** Encapsulation (`Book` POJO class with getters/setters) and Method Overriding (`toString()`)
- **IDE:** Eclipse IDE

## Project Structure
```text
Book_Management_1/
└── src/
    └── com/
        └── First/
            ├── Book.java         # POJO model representing a Book entity
            └── Executions.java   # Main driver class with console menu and CRUD logic
```

## How to Run
1. Clone or download the repository.
2. Open the project in **Eclipse IDE** (or any Java IDE), ensuring the package structure matches `com.First` (or update the `package` declaration if placed in a different package).
3. Run `Executions.java` as a **Java Application**.
4. Follow the on-screen menu prompts (`1`–`6`, or `q` to quit).

> **Note:** When entering the Book Name or Author Name in the console, avoid spaces (e.g., use `CleanCode` or `RobertMartin`) because inputs are read using `Scanner.next()`.