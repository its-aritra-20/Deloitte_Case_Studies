package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Members extends Book{
	private String name;
	public Members(String name) {
		this.name=name;
	}
	public void borrowBook(Book b) {
		if(!b.isBorrowed()) {
			b.borrow();
			System.out.println(name+" borrowed "+b.getTitle());
		}
		else {
			System.out.println("Book already Borrowed");
		}
	}
	public void returnBook(Book b) {
		b.returnBook();
		System.out.println(name+" returned "+b.getTitle());
	}
	
}
