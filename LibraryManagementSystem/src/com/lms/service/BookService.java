package com.lms.service;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.lms.database.*;

import com.lms.dto.Book;
import com.lms.dto.BookingDetails;



public class BookService {
	Scanner sc=new Scanner(System.in);

	public void searchBySrNo(Connection conn) throws SQLException{
		System.out.println("enter Serial No. Book.");
		int srNo=sc.nextInt();
		
		
		Bookdao dao=new Bookdao();
		Book book=dao.getBooksBySno(conn,srNo);
		if(book!=null) {
			System.out.println("===Book Details===");
			
			System.out.println("Sr_no:"+book.getSrNo()+"Book Name:"+book.getBookName()+"Author Name:"+ book.getAuthorName() +", Quantity: " + book.getBookQty());
			
			
		}
		else {
			System.out.println("No Book for Serial No"+srNo+"Found.");
			
		}
		
		
}
	public void searchByAutorName(Connection conn) throws SQLException{
		
		System.out.println("enter Autor Name of Book.");
		String autorName=sc.nextLine();
		Bookdao dao=new Bookdao();
	
		Book book=dao.getBooksByAuthorName(conn,autorName);
		if(book!=null) {
			System.out.println("===Book Details===");
			System.out.println("Sr_no:"+book.getSrNo()+"Book Name"+book.getBookName()+"Autor Name:"+ book.getAuthorName() +", Quantity: " + book.getBookQty());
			
			
		}
		else {
			System.out.println("No Book for Autor Name"+autorName+"Found.");
			
		}	
}
	public void addBook(Connection conn) throws SQLException {
		System.out.println("Enter Serial No of Book:");
		int srNo = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter Book Name:");
		String bookName = sc.nextLine();

		System.out.println("Enter Author Name:");
		String authorName = sc.nextLine();

		System.out.println("Enter Quantity of Books:");
		int qty = sc.nextInt();

		Bookdao dao = new Bookdao();
		Book book = dao.getBooksBySnoOrBookName(conn, authorName, srNo);

		if (book != null) {
			System.out.println("Book details exist into our system. Please save with other book.");
			return;
		}

		Book input = new Book();
		input.setAuthorName(authorName);
		input.setBookName(bookName);
		input.setBookQty(qty);
		input.setSrNo(srNo);

		dao.saveBook(conn, input);
	}

	public void getAllBooks(Connection conn) throws SQLException {
		Bookdao dao = new Bookdao();
		List<Book> books = dao.getAllBooks(conn);

		System.out.println("+------------+--------------------+------------------+------------+");
		System.out.println("| Book Sr No | Name               | Auth Name        | Quantity   |");
		System.out.println("+------------+--------------------+------------------+------------+");

		for (Book book : books) {
			System.out.printf("| %-10s | %-18s | %-16s | %-10s | \n", book.getSrNo(), book.getBookName(),
					book.getAuthorName(), book.getBookQty());
			System.out.println("+------------+--------------------+------------------+------------+");
		}
	}

	public void updateBookQty(Connection conn) throws SQLException {
		System.out.println("Enter Serial No of Book:");
		int srNo = sc.nextInt();

		Bookdao dao = new Bookdao();
		Book book = dao.getBooksBySno(conn, srNo);

		if (book == null) {
			System.out.println("Book not available.");
			return;
		}

		System.out.println("Enter No of Books to be Added:");
		int qty = sc.nextInt();

		Book input = new Book();
		input.setBookQty(book.getBookQty() + qty);
		input.setSrNo(srNo);

		dao.updateBookQty(conn, input);
	}

	public void checkOutBook(Connection conn) throws SQLException {
		StudentDao dao = new StudentDao();

		System.out.println("Enter Reg Number:");
		String regNum = sc.nextLine();

		boolean isExist = dao.getStudentByRegno(conn, regNum);

		if (!isExist) {
			System.out.println("Student is not Registered. Get Registered First.");
			return;
		}

		getAllBooks(conn);

		System.out.println("Enter Serial No of Book to be Checked Out.");
		int sNo = sc.nextInt();

		Bookdao bookDao = new Bookdao();
		Book book = bookDao.getBooksBySno(conn, sNo);

		if (book == null) {
			System.out.println("Book is not available.");
			return;
		}

		book.setBookQty(book.getBookQty() - 1);

		int id = dao.getStudentByRegno_(conn, regNum);

		dao.saveBookingDetails(conn, id, book.getId(), 1);
		bookDao.updateBookQty(conn, book);
	}

	public void checkInBook(Connection conn) throws SQLException {
		StudentDao dao = new StudentDao();

		System.out.println("Enter Reg Number:");
		String regNum = sc.nextLine();

		boolean isExist = dao.getStudentByRegno(conn, regNum);

		if (!isExist) {
			System.out.println("Student is not Registered. Get Registered First.");
			return;
		}
		
		int id = dao.getStudentByRegno_(conn, regNum);
		List<BookingDetails> bookingDetails = dao.getBookDetailsId(conn, id);
		
		bookingDetails.stream().forEach(b -> System.out.println(b.srNo + "\t\t\t" + b.bookName + "\t\t\t" + b.authorName));
		
		System.out.println("Enter Serial Number of Book to be Checked In:");
		int sNo = sc.nextInt();
		
		BookingDetails filterDetails = bookingDetails.stream().filter(b -> b.getSrNo() == sNo).findAny().orElse(null);
		
		Bookdao bookDao = new Bookdao();
		Book book = bookDao.getBooksBySno(conn, sNo);
		book.setBookQty(book.getBookQty() + 1);
		
		bookDao.updateBookQty(conn, book);;
		dao.deleteBookingDetails(conn, filterDetails.getId());
		
	}
}