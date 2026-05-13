package com.user.servlet.controller;

import java.io.IOException;

import com.user.model.User;
import com.user.service.LoginService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String Class = "LoginServlet.doPost";
		System.out.println("Enter: " + Class);

		String username = req.getParameter("username");
		String password = req.getParameter("password");

		User foundUser = LoginService.matchUsernamePassword(username, password);

		if (foundUser != null) {
			HttpSession s = req.getSession();
			s.setAttribute("user", foundUser);
			System.out.println("Calling Dashboard from class: ");
			resp.sendRedirect("dashboard");
		} else {
			resp.getWriter().write("Invalid username or password in Class: " + Class);
		}

	}
}
