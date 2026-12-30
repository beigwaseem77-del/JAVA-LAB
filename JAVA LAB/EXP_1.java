class Book {
    int bookId;
    String title;
    String author;
    String publisher;
    double price;
 
    // Default constructor
    Book() {
        bookId = 101;
        title = "The Alchemist";
        author = "Paulo Coelho";
        publisher = "HarperCollins";
        price = 399.0;
    }
 
    // Parameterised constructor
    Book(int id, String title, String author, String publisher, double price) {
        this.bookId = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
    }
 
    // Overloaded constructor
    Book(int id, String title, String author) {
        this.bookId = id;
        this.title = title;
        this.author = author;
        this.publisher = "Penguin";
        this.price = 299.0;
    }
 
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
        System.out.println("Price: Rs." + price);
        System.out.println("--------------------------");
    }
 
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book(102, "Atomic Habits", "James Clear", "Penguin", 550.0);
        Book b3 = new Book(103, "The Psychology of Money", "Morgan Housel");
 
        b1.display();
        b2.display();
        b3.display();
    }
}