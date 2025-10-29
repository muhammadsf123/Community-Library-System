package main.java.com.example.project;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DatabaseManager db = new DatabaseManager();

        while (true) {
            System.out.println("\n===== Library System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // clear buffer

                switch (choice) {
                    case 1:
                        System.out.print("Enter book title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter book author: ");
                        String author = scanner.nextLine();
                        db.addBook(title, author);
                        System.out.println("Book added!");
                        break;
                    case 2:
                        db.getAllBooks().forEach(System.out::println);
                        break;
                    case 3:
                        System.out.print("Enter book title to search: ");
                        String searchTitle = scanner.nextLine();
                        Book found = db.searchBook(searchTitle);
                        System.out.println(found != null ? found : "Book not found");
                        break;
                    case 4:
                        System.out.print("Enter book title to delete: ");
                        String deleteTitle = scanner.nextLine();
                        boolean deleted = db.deleteBook(deleteTitle);
                        System.out.println(deleted ? "Deleted successfully" : "Book not found");
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please choose 1–5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                scanner.nextLine();
            }
        }
    }
}