package com.user.servlet.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String Class = "DashboardServlet.doget()";
		//Implementation of session for User
		
		resp.setContentType("text/html");
		resp.getWriter().write("dashboard.jsp");
		resp.sendRedirect(req.getContextPath()+"/dashboard.jsp");

	}

}
