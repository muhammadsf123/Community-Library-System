package main.java.com.example.project;

public class EBook extends Book {
    private double fileSizeMB;   // File size in megabytes
    private String format;       // e.g., PDF, EPUB, MOBI

    public EBook() {}

    public EBook(String title, String author, double fileSizeMB, String format) {
        super(title, author);
        this.fileSizeMB = fileSizeMB;
        this.format = format;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }

    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    @Override
    public String toString() {
        return super.toString() + " [E-Book, Size: " + fileSizeMB + "MB, Format: " + format + "]";
    }
}