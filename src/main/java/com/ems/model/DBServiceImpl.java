package com.ems.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBServiceImpl implements DBService {

	private Connection con;
	private Statement stmt;

	@Override
	public void connectDB() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/emsdbpsa", "root", "admin");
			stmt = con.createStatement();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean verifyLogin(String email, String password) {
		try {
			ResultSet rs = stmt
					.executeQuery("select * from user where email='" + email + "' and password='" + password + "'");
			return rs.next();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public ResultSet getUserByEmail(String email) {
		try {
			ResultSet rs = stmt.executeQuery("select * from user where email='" + email + "'");
			return rs;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean createRegistration(String name, String course, String email, String mobile, int userId) {
		try {
			int rs = stmt.executeUpdate("insert into registration (name,course,email,mobile,user_id) values('" + name
					+ "', '" + course + "', '" + email + "', '" + mobile + "', '" + userId + "')");
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public ResultSet getRegistrationByUserId(int userId) {
		try {
			ResultSet result = stmt.executeQuery("select * from registration where user_id='" + userId + "'");
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
