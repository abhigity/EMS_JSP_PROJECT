package com.ems.controller;

import java.io.IOException;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.ems.model.DBServiceImpl;

@WebServlet("/readRegistration")
public class ReadRegistration extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
    public ReadRegistration() {
        super();
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession(false);
			String email = (String)session.getAttribute("email");
			
			DBServiceImpl service = new DBServiceImpl();
			service.connectDB();
			
			ResultSet user = service.getUserByEmail(email);
			
			int UserId = 0;
			
			if(user.next()) {
				UserId = user.getInt(1);
			}
			ResultSet registrations = service.getRegistrationByUserId(UserId);
			
			request.setAttribute("registrations", registrations);
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/list_registrations.jsp");
			rd.forward(request, response);
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	}

}
