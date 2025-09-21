package com.lms;
import java.sql.SQLException;

import com.lms.login.LoginService;


public class librarymanagementsystem {
	public static void main(String args[])throws ClassNotFoundException,SQLException {
		System.out.println("************WELCOME TO THE COLLEGE LIBRARY**************");
		System.out.println("please do login first to accessing the menu");
		
		LoginService loginService=new LoginService();
		loginService.DoLogin();
	}
}