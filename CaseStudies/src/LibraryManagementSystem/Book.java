package LibraryManagementSystem;

public class Book {
	private String title;
	private String author;
	private String isbn;
	private boolean isBorrowed=false;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	public boolean isBorrowed() {
		return this.isBorrowed;
	}
	public void borrow() {
		this.isBorrowed=true;
	}
	public void returnBook() {
		this.isBorrowed=false;
	}
	
	
}
