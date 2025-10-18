package com.flowControl;

public class creatBook {
private String title;
private String author;
private double price;
private String isbn;

public creatBook(String title, String author, double price, String isbn) {
	this.title = title;
	this.author = author;
	this.price = price;
	this.isbn = isbn;
}
public void displayBookInfo() {
	System.out.println("Title = " + this.title + "Author = " + this.author + "Price = " + this.price + "ISBN = " + this.isbn);
}
}
