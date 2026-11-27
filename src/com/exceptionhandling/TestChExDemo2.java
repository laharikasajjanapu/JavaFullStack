package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestChExDemo2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
//		Unhandled exception type ClassNotFoundException
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		
//		Unhandled exception type SQLException
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3307/jdbc76","root","root");
		
		Statement st=con.createStatement();
		
		String sql="select * from student";
		
		ResultSet rs=st.executeQuery(sql);
		
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getInt(3));
			System.out.println("--------------");
		}
	}

}
