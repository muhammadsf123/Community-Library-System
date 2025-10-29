package main.java.com.example.project;

public class PrintedBook extends Book {
    private int pages;

    public PrintedBook() {}

    public PrintedBook(String title, String author, int pages) {
        super(title, author);
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return super.toString() + " [Printed Book, Pages: " + pages + "]";
    }
}
