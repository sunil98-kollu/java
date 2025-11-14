package com.org.jdbccon;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FIrstJdbc {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		Connection conec=DriverManager.getConnection("jdbc:mysql://localhost:3306/ashokitdb","root","Root@12345" );
		 System.out.println("connected");
		 Statement stmt=conec.createStatement();
		// int rec=stmt.executeUpdate("INSERT INTO book VALUES(103,'Ra3ma',53000)");
			//System.out.println(rec+"account inserted");
			
		 ResultSet result=stmt.executeQuery("select  * from  book" );
		 while(result.next()) {
			System.out.println(result.getInt(1)+result.getString(2));
		 }
			System.out.println(result+"account inserted");
			
		 stmt.close();
			conec.close();
			
	}

}
