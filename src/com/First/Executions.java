package com.First;
import java.util.*;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;
import java.util.HashMap;
public class Executions {
	public static void main(String[] args) {
		System.out.println("=== WELCOME TO BOOK MANAGEMENT SYSTEM ===");
		Scanner sc = new Scanner(System.in);

		// HashMap for CRUD operations (Key = Book ID, Value = Book Object)
		Map<String, Book> bookMap = new HashMap<String, Book>();

		// Stack to track recently added books (Last-In, First-Out)
		Stack<Book> recentBooks = new Stack<Book>();

		while (true) {
			System.out.println("\n1. Add Book");
			System.out.println("2. Search Book by ID");
			System.out.println("3. Update Book Details");
			System.out.println("4. Delete Book");
			System.out.println("5. View All Books");
			System.out.println("6. View Last Added Book (Stack)");
			System.out.println("Press 'q' to Exit");

			System.out.print("Enter your choice: ");
			String choice = sc.next();

			if (choice.equalsIgnoreCase("q")) {
				System.out.println("Exiting Book Management System...");
				break;
			}

			switch (choice) {
			case "1":
				// CREATE
				System.out.print("Enter Book ID: ");
				String id = sc.next();
				System.out.print("Enter Book Name (no spaces): ");
				String name = sc.next();
				System.out.print("Enter Author Name (no spaces): ");
				String author = sc.next();
				System.out.print("Enter Book Price: ");
				double price = sc.nextDouble();

				Book newBook = new Book(id, name, author, price);
				bookMap.put(id, newBook);
				recentBooks.push(newBook);
				System.out.println("Book added successfully!");
				break;

			case "2":
				// READ (Single Book)
				System.out.print("Enter Book ID to search: ");
				String searchId = sc.next();
				if (bookMap.containsKey(searchId)) {
					System.out.println("Book Found: " + bookMap.get(searchId));
				} else {
					System.out.println("Book not found!");
				}
				break;

			case "3":
				// UPDATE
				System.out.print("Enter Book ID to update: ");
				String updateId = sc.next();
				if (bookMap.containsKey(updateId)) {
					System.out.print("Enter New Book Name: ");
					String newName = sc.next();
					System.out.print("Enter New Author Name: ");
					String newAuthor = sc.next();
					System.out.print("Enter New Price: ");
					double newPrice = sc.nextDouble();

					Book b = bookMap.get(updateId);
					b.setBookName(newName);
					b.setAuthor(newAuthor);
					b.setPrice(newPrice);
					System.out.println("Book updated successfully!");
				} else {
					System.out.println("Book not found!");
				}
				break;

			case "4":
				// DELETE
				System.out.print("Enter Book ID to delete: ");
				String deleteId = sc.next();
				if (bookMap.remove(deleteId) != null) {
					System.out.println("Book deleted successfully!");
				} else {
					System.out.println("Book not found!");
				}
				break;

			case "5":
				// READ ALL
				if (bookMap.isEmpty()) {
					System.out.println("No books available in the system.");
				} else {
					System.out.println("--- All Books ---");
					for (Book b : bookMap.values()) {
						System.out.println(b);
					}
				}
				break;

			case "6":
				// STACK PEEK
				if (!recentBooks.isEmpty()) {
					System.out.println("Last Added Book: " + recentBooks.peek());
				} else {
					System.out.println("No books added yet.");
				}
				break;

			default:
				System.out.println("Invalid choice! Please try again.");
				break;
			}
		}
		sc.close();
	}
}
