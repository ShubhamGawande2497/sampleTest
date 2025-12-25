package com.LibraryManagement.LibraryManagementLLD;
import java.util.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryManagementLldApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementLldApplication.class, args);
	}

}

class Library{

	String name;
	Address location;
	List<BookItem> books;
}

class Address{
	int pinCode;
	String street;
	String city;
	String state;
	String country;
}

class Book{
	String uniqueIDNumber;
	String title;
	List<Author> authors;
	BookType bookType;
}

class bookItem extends Book{
	String barcode;
	Date publicationDate;
	Rack rackLocation;
	BookStatus bookStatus;
	Date issueDate;
}

public enum BookType{
	SCINTIFIC, ROMANTIC, FANTACY, DRAMA;
}

public enum BookFormat{
	HARDCOVER, PAPERBACK, NEWSPAPER, JOURNAL;
}

public enum BookStatus{
	ISSUES, AVAILABLE, RESERVED, LOST;
}

class Rack{
	int number;
	String locationId;
}

class Person{
	String firstName;
	String LastName;
}

class Author extends Person{
	List<Book> booksPublished;
}

class SystemUsers extends Person{
	String email;
	String phoneNumber;
	Account account;
}

class Member extends SystemUsers{
	int totalBookCheckedOut;
	Search searchObj;
	BookIssueService issueService;
}

class Librarian extends SystemUsers{
	Search searchObj;
	BookIssueService issueService;

	public void addBookItem(bookItem bookItem);
	public BookItem deleteBookItem(String barcode);
	public BookItem editBookItem(String bookItem);

}

class Account{
	String userName;
	String password;
	int accountId;
}

class Search {
	public List<BookItem> getBookByTitle(String title);
	public List<BookItem> getBookByAuthor(Author author);
	public List<BookItem> getBookByType(BookType bookType);
	public List<BookItem> getBookByPublicationDate(Date publicationDate);
}

class BookIssueService{
	FineService fineService;

	public BookReservationDetail getReservationDetail(BookItem book);
	public void updateReservationDetails(BookReservationDetail bookReservationDetail);
	public BookReservationDetail reserveBook(BookItem book, SystemUser user);
	public BookIssueDetail issueBook(BookItem book, SystemUser user);
	public BookIssueDetail renewBook(BookItem book, SystemUser user);
	public void returnBook(BookItem book, SystemUser user);
}

class BookLending{
	BookItem book;
	Date startDate;
	SystemUser user;
}

class BookReservationDetail extends BookLending{
	ReservationStatus reservationStatus;
}

class BookIssueDetail extends BookLending{
	Date dueDate;
}

class FineService{
	public fine calculateFine(BookItenm book, SystemUser user, int days);
}

class Fine{
	Date fineDate;
	BookItem book;
	SystemUser user;
	Double fineValue;
}