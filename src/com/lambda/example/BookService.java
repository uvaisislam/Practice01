package com.lambda.example;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BookService {

	public List<Book> getBooksInSortedOrder(){
		
		List<Book> books = new BookDAO().getBooks();
		Collections.sort(books, (b1, b2) -> b2.getName().compareTo(b1.getName()));
		
		return books;
	}
	
	public static void main(String[] args) {
		BookService bookService = new BookService();
		System.out.println(bookService.getBooksInSortedOrder());
	}
}

/*
 * class MyComaparator implements Comparator<Book>{
 * 
 * public int compare(Book b1, Book b2) { return
 * b1.getName().compareTo(b2.getName()); } }
 */
