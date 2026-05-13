package com.user.servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


public class Logout extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String Class = "Logout.doget()";
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("doGet: "+Class);
		
		HttpSession s = request.getSession(false);
		if(s!= null) {
			s.invalidate();
		}
		//request.getRequestDispatcher("/logout.jsp").forward(request, response);
		response.sendRedirect("logout.jsp");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("calling Class: "+Class);
	}

}
