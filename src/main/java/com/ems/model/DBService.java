package com.ems.model;

import java.sql.ResultSet;

public interface DBService {
	
	public void connectDB();
	public boolean verifyLogin(String email , String password);
	
	public ResultSet getUserByEmail(String email);
	public boolean createRegistration(String name, String course, String emailId, String mobile, int userId);
	
	public ResultSet getRegistrationByUserId(int userId);
}
