package java_class_andObject;

public class Book {
	 String title;
	    String author;
	    double price;

	    void displayBookDetails() {
	        System.out.println("Book Title: " + title);
	        System.out.println("Author: " + author);
	        System.out.println("Price: " + price);
	    }

	    public static void main(String[] args) {
	        Book b = new Book();
	        b.title = "Java Basics";
	        b.author = "Ramesh Kumar";
	        b.price = 450.50;

	        b.displayBookDetails();
	    }

}
