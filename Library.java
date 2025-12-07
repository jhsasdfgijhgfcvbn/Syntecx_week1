package Week_1;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
	private String title;
	private String author;
	private boolean isAvailable;

	public Book(String title, String author, boolean isAvailable) {
		super();
		this.title = title;
		this.author = author;
		this.isAvailable = isAvailable;
	}

	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", isAvailable=" + isAvailable + "]";
	}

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

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

}

class LibraryManage {
	private ArrayList<Book> books = new ArrayList<>();

	public void addBook(String title, String author) {
		Book newBook = new Book(title, author, true);
		books.add(newBook);
		System.out.print("Book Added Successfully");

	}

	public void displayBooks() {
		if (books.isEmpty()) {
			System.out.println("No Books available in the library");

		} else {
			System.out.println("Available books in the library");
			for (Book book : books) {
				System.out.println(book);
			}
		}
	}

	public void borrowBook(String title) {
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				if (book.isAvailable()) {
					book.setAvailable(false);
					System.out.println("You have successfully borrowed: " + title);
				} else {
					System.out.println("Sorry, the book is currently borrowed");
				}
				return;
			}
			
			
		}
		System.out.println("Book not found in the library: ");
	}

	public void returnBook(String title) {
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				if (!book.isAvailable()) {
					book.setAvailable(true);
					System.out.println("You have successfully returned: " + title);
				} else {
					System.out.println("This book wasn't borrowed:");
				}
				return;
			}
			
		}
		System.out.println("Book not found in the library:");
	}

}

public class Library {

	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LibraryManage libraryManage = new LibraryManage();
		boolean exit = false;
		while (!exit) {
			System.out.println("\n====Library Management System====");
			System.out.println("1. Add a new Book");
			System.out.println("2. Display All Book");
			System.out.println("3. Borrow a  Book");
			System.out.println("4. Return a  Book");
			System.out.println("5. Exit");
			System.out.println("Enter Your Choice");

			int choice = scanner.nextInt();
			scanner.nextLine();
			switch (choice) {
			case 1:
				addBookToLibrary(libraryManage);
				break;
			case 2:
				libraryManage.displayBooks();
				break;
			case 3:
				borrowBookFromLibrary(libraryManage);
				break;
			case 4:
				returnBookToLibrary(libraryManage);
				break;
			case 5:
				exit = true;
				System.out.println("Exiting the librarymanagement system...Good Bye!");
				break;
			default:
				System.out.println("Invalid Chocie,,, Try again later");

			}
		}
	}

	private static void addBookToLibrary(LibraryManage libraryManage) {
		System.out.println("Enter the title of the book");
		String title = scanner.nextLine();
		System.out.println("Enter the author of the book");
		String author = scanner.nextLine();
		libraryManage.addBook(title, author);
	}

	private static void borrowBookFromLibrary(LibraryManage libraryManage) {
		System.out.println("Enter the title of the book to borrow:");
		String title = scanner.nextLine();
		libraryManage.borrowBook(title);
	}

	private static void returnBookToLibrary(LibraryManage libraryManage) {
		System.out.println("Enter the title of the book to return:");
		String title = scanner.nextLine();
		libraryManage.returnBook(title);
	}

}
