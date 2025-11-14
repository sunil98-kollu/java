package com.org.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class One {
	public static void main(String[] args) throws SQLException {
		Connection conec=DriverManager.getConnection("jdbc:mysql://localhost:3306/book","root","Root@12345" );
 System.out.println("connected");
 Statement stmt=conec.createStatement();
 int rec=stmt.executeUpdate("INSERT INTO ACCOUNT VALUES(104,'Rama',5000)");
	System.out.println(rec+"account inserted");
	stmt.close();
	conec.close();
	}
    

}
