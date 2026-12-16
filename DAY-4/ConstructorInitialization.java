public class ConstructorInitialization {
    public static void main(String[] args) {
        Book book = new Book("The Hobbit", "J.R.R. Tolkien", 12.99);
        book.displayDetails();
    }
}

class Book {
    private String file;
    private String author;
    private double price;

    Book(String file, String author, double price) {
        this.file = file;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("File: " + file);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}
