package library_management_system;

import java.util.Objects;

public class Book {
	private String isbn;
	private String name;
	
	public Book(String isbn, String name) {
		super();
		this.isbn = isbn;
		this.name = name;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public boolean equals(Object obj) {
		if(this==obj) {
			return true;
		}
		if(obj==null||getClass()!=obj.getClass()) {
			return false;
		}
		Book b=(Book)obj;
		return isbn.equals(b.isbn);
	}
	public int hashCode() {
		return isbn.hashCode();
	}

	
}
