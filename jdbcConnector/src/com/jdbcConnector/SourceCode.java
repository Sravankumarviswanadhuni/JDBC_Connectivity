package com.jdbcConnector;
import java.sql.*;


public class SourceCode {

	public static void main (String [] args) throws ClassNotFoundException, SQLException
	{
		String username = "root";
		String url ="jdbc:mysql://localhost:3306/jdbc";
		String password = "Sravan@567";
		String uname = "ali";
		int userage = 40;
		String query ="insert into jdbcdata (name,age) values ('"+uname+"' , "+userage+")";
		
		
		Class.forName("com.mysql.jdbc.Driver");
		Connection con = DriverManager.getConnection(url ,username,password);
		Statement st = con.createStatement();
		int count  = st.executeUpdate(query);
		
		System.out.println(count + "no of rows effected");	
		st.close();
		con.close();
	}
}
 