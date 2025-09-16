package library_book_catalogue;

import java.util.Objects;

public class Book implements Comparable<Book>{
	private String title;
	private int publication_year;
	public Book(String title, int publication_year) {
		super();
		this.title = title;
		this.publication_year = publication_year;
	}
	public int compareTo(Book b) {
		return this.title.compareTo(b.title);
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getPublication_year() {
		return publication_year;
	}
	public void setPublication_year(int publication_year) {
		this.publication_year = publication_year;
	}
	
	public boolean equals(Object obj) {
		if(this==obj) {
			return true;
		}
		else if(obj==null || getClass()!=obj.getClass()) {
			return false;
		}
		Book b=(Book)obj;
		return title.equals(b.title)&& (publication_year==b.publication_year);
	}
	public int hashCode() {
		return Objects.hash(title,publication_year);
	}
	public String toString() {
		return "Title: "+getTitle()+" Publication Year: "+getPublication_year();
	}
	
}
