package com.user.servlet;

import java.io.IOException;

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
		String username = req.getParameter("username");
		String password = req.getParameter("password");

		System.out.println(username + " " + password);

		if ("admin".equals(username) && "123".equals(password)) {

			HttpSession s = req.getSession();
			s.setAttribute("user", username);
			System.out.println(s);
			resp.sendRedirect("/dashboard");
		} else {
			resp.getWriter().write("Invalid username or password");
		}

	}
}
