package main.java.com.example.project;

public class Book {
    private String title;
    private String author;

    public Book() {} // Default constructor needed for Gson

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author;
    }
}
