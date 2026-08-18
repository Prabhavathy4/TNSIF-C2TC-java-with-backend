package com.tnsif.oops.test;

public class Book {
private String isbn;
private boolean isAvailable;
// Constructor
public Book(String isbn, boolean isAvailable) {
this.isbn = isbn;
this.isAvailable = isAvailable;
}
// Getters
public String getIsbn() {
return isbn;
}
public boolean getIsAvailable() {
return isAvailable;
}
// Method to borrow book
public void borrowBook() {
isAvailable = false;
}
public static void main(String args[]) {
	Book b=new Book("B404", true);
	System.out.println("Book ID: "+b.getIsbn()+" is available?: "+b.getIsAvailable());
}
}
