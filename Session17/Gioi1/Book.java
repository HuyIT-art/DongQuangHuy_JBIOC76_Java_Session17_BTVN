package Session17.Gioi1;

public class Book {
    private int id;
    private String title;
    private String author;
    private int publishedYear;
    private double price;

    public Book() {}

    public Book(String title, String author, int year, double price) {
        this.title = title;
        this.author = author;
        this.publishedYear = year;
        this.price = price;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPublishedYear() { return publishedYear; }
    public double getPrice() { return price; }
}