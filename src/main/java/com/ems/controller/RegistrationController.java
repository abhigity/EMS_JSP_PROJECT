package com.ems.controller;

import java.io.IOException;
import java.sql.ResultSet;
import java.lang.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.ems.model.DBServiceImpl;

@WebServlet("/registrationController")
public class RegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String String = null;
	
    public RegistrationController() {
        super();
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		String email = (String)session.getAttribute("email");
		try {
			DBServiceImpl service = new DBServiceImpl();
			service.connectDB();
			ResultSet rs = service.getUserByEmail(email);
			int userId = 0;
			while(rs.next()) {
				userId = rs.getInt(1);
			}
			String name = request.getParameter("name");
			String course = request.getParameter("course");
			String emailId = request.getParameter("email");
			String mobile = request.getParameter("mobile");
			
			service.createRegistration(name, course, emailId, mobile, userId);
			
			request.setAttribute("message", "Registration Successful");
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/Registration.jsp");
			rd.forward(request, response);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
