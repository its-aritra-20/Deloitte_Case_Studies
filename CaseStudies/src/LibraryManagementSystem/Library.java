package LibraryManagementSystem;

public class Library {
	public static void main(String[] args) {
		Book b1=new Book();
		b1.setAuthor("Aritra");
		b1.setTitle("1st book");
		b1.setIsbn("120");
		Book b2=new Book();
		b2.setAuthor("Chakraborty");
		b2.setTitle("2nd book");
		b2.setIsbn("240");
		
		Members m1=new Members("Virat");
		m1.borrowBook(b2);
		m1.returnBook(b2);
		m1.borrowBook(b1);
		m1.borrowBook(b1);
		
	}
}
