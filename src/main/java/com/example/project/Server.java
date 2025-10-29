package main.java.com.example.project;

import static spark.Spark.*;
import com.google.gson.Gson;
import main.java.com.example.project.DatabaseManager.*;

public class Server {
    public static void main(String[] args) {
        DatabaseManager db = new DatabaseManager();
        Gson gson = new Gson();

        // Serve static frontend from src/main/resources/web
        staticFiles.location("/web");

        // Default route to serve index.html
        get("/", (req, res) -> {
            res.redirect("/index.html");
            return null;
        });

        // Get all books
        get("/api/books", (req, res) -> db.getAllBooks(), gson::toJson);

        // Add book
        post("/api/books", (req, res) -> {
            Book book = gson.fromJson(req.body(), Book.class);
            db.addBook(book.getTitle(), book.getAuthor());
            return "Book added";
        });

        // Delete book
        delete("/api/books/:title", (req, res) -> {
            boolean deleted = db.deleteBook(req.params(":title"));
            return deleted ? "Book deleted" : "Book not found";
        });

        // Search book
        get("/api/books/search/:title", (req, res) -> {
            Book found = db.searchBook(req.params(":title"));
            res.type("application/json");
            return found != null ? gson.toJson(found) : "{}";
        });
    }
}