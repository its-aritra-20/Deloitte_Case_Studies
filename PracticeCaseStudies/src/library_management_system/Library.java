package library_management_system;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
	private Map<String, Book> library;

	Library() {
		library = new HashMap<String, Book>();
	}

	public void addBook(Book b) {
		if (library.containsKey(b.getIsbn())) {
			System.out.println("Book already exists!!");
			return;
		}
		library.put(b.getIsbn(), b);
		System.out.println("ISBN: " + b.getIsbn() + " Book: " + b.getName() + " is added");

	}
	public void searchBookByISBN(String isbn) {
		if(library.containsKey(isbn)) {
			System.out.println(library.get(isbn).getName()+" is found with given ISBN :"+isbn);
			return;
		}
		System.out.println("ISBN not found!!");
	}
	public void displayByTitles() {
		List<Book> sortedLibrary=new ArrayList<>(library.values());
		sortedLibrary.sort(Comparator.comparing(Book::getName));
		for(Book b:sortedLibrary) {
			System.out.println("ISBN: " + b.getIsbn() + " Book: " + b.getName());
		}
	}
	
}
