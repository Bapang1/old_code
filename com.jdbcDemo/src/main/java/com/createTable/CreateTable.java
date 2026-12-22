package com.createTable;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306","root","Shrinika@0317");
		Statement st = con.createStatement();
		st.execute("create database eva");
		System.out.println("Database Executed Sucessfuly");
		//st.execute("create table student(id int,name varchar(20),age int)");
		//System.out.println("Create Table Sucessfuly");
		
	}

}
