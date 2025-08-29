package com.lambda.example;

import java.util.ArrayList;
import java.util.List;

public class BookDAO {

	public List<Book> getBooks() {
		
		List<Book> books = new ArrayList<Book>();
		books.add(new Book(1, "Java", 500));
		books.add(new Book(2, ".Net", 800));
		books.add(new Book(3, "C#", 600));
		
		return books;
		
	}
}
