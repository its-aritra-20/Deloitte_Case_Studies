package library_book_catalogue;

public class LibraryDriver {
	public static void main(String[] args) {
		BookRegistry br=new BookRegistry();
		br.addBook("Golpo", 2025);
		br.addBook("Story", 2024);
		br.addBook("Horror", 2024);
		br.showAll();
		br.showDescendingView();
	}
}
