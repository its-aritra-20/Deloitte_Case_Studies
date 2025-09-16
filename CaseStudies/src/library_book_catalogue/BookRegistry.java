package library_book_catalogue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class BookRegistry {
	private TreeSet<Book> tb=new TreeSet<Book>();
	public void addBook(String title,int year) {
		Book b=new Book(title,year);
		if(tb.contains(b)) {
			System.out.println("Book already exists");
			return;
		}
		tb.add(b);
	}
	public void showAll() {
		for(Book b:tb) {
			System.out.println(b);
		}
	}
	public void showDescendingView() {
		for(Book b:tb.descendingSet()) {
			System.out.println(b);
		}
	}
//	public void sortByTitle() {
//		ArrayList<Book> ab=new ArrayList<Book>(tb);
//		Collections.sort(ab);
//		System.out.println("Sort by title");
//		for(Book b:ab) {
//			System.out.println(b);
//		}
//	}
	
}
