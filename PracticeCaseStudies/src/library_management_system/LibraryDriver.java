package library_management_system;

public class LibraryDriver {
	public static void main(String[] args) {
		Library library=new Library();
		Book b1=new Book("123","Story");
		Book b2=new Book("234","Poem"); 
		Book b3=new Book("234","Haunted");
		Book b4=new Book("345","Short story");
		
		library.addBook(b1);
		library.addBook(b2);
		library.addBook(b3);
		library.addBook(b4);
		
		library.searchBookByISBN("100");
		library.searchBookByISBN("345");
		
		library.displayByTitles();
		
	}
}
