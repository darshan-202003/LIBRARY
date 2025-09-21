package com.lms.login;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import com.lms.database.*;

import com.lms.service.BookService;
import com.lms.service.StudentService;


public class LoginService {
	Scanner sc=new Scanner(System.in);
	public void DoLogin()throws ClassNotFoundException,SQLException {
		System.out.println("please provide username:");
		String userName=sc.nextLine();
		
		System.out.println("please provide password:");
		String password=sc.nextLine();
		
		try (Connection conn=databaseconnection.getConnection()){
			logindatabase Logindatabase=new logindatabase(); 
			String userType=Logindatabase.DoLogin(conn, userName, password);
			
			if(userType == null) {
				System.out.println("Invalid user");
				return;
			}
			System.out.println("Login success . you logged in as a "+ userType +", Please select from below options." );
			
			if(userType.equals("admin")) {
				displayAdminMenu(conn);
				
			}
			else {
				displayStudentMenu(conn);			}
		}
		
	}
	
	public void displayAdminMenu(Connection conn) throws SQLException {
		int choice;
		BookService bookService = new BookService();
		StudentService studentService = new StudentService();
		do {
			
		System.out.println("====================.");

		System.out.println("1.Search a book.");
		System.out.println("2.Add a book.");
		System.out.println("3.upgarde quantity of  a book.");
		System.out.println("4.show all book.");
		System.out.println("5.Register Student.");
		System.out.println("6.show all registered students.");
		System.out.println("7.Exit From Application.");
		System.out.println("=====================");
		
		System.out.println("Please enter your choice");
		
		choice=sc.nextInt(); 
		
		
		switch(choice) {
				case 1:
					searchBook(conn);
					break;
				case 2:
					bookService.addBook(conn);
					break;
				case 3:
					bookService.updateBookQty(conn);
					break;
				case 4:
					bookService.getAllBooks(conn);
					break;
				case 5:
					studentService.addStudent(conn);
					break;
				case 6:
					studentService.getAllStudents(conn);
					break;
				case 7:
					System.out.println("Thank You for using Library Managemnet System.");
					System.exit(0);
					break;
				default:
					System.out.println("Please select valid option.");
			}
		
		}while(choice!=7);
	} 
	
	public void displayStudentMenu(Connection conn) throws SQLException {
		int choice;
		BookService bookService = new BookService();
		StudentService studentService = new StudentService();

		do {
			System.out.println("========================================");
			System.out.println(" 1. Search a Book.");
			System.out.println(" 2. Check out Book.");
			System.out.println(" 3. Check in Book.");
			System.out.println(" 4. Exit From Application.");
			System.out.println("========================================");

			System.out.println("Please Enter your choice.");

			choice = sc.nextInt();

			switch (choice) {
			case 1:
				searchBook(conn);
				break;
			case 2:
				bookService.checkOutBook(conn);
				break;
			case 3:
				bookService.checkInBook(conn);
				break;
			case 4:
				System.out.println("Thank You for using Library Managemnet System.");
				System.exit(0);
				break;
			default:
				System.out.println("Please select valid option.");
			}

		} while (choice != 4);
	}
	
	private void searchBook(Connection conn) throws SQLException {
		BookService bookservice=new BookService();
		System.out.println("1:Search with Book Serial No.");
		System.out.println("2:Search with Book's Author Name.");
		System.out.println("please enter your option.");
		
		int choice =sc.nextInt();
		
		switch(choice) {
		case 1:
			bookservice.searchBySrNo(conn);
			break;
		case 2:
			bookservice.searchByAutorName(conn);
			break;
	
		}
	}

}

