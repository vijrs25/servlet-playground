package com.user.servlet.controller;

import java.io.IOException;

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
		String username = req.getParameter("username");
		String password = req.getParameter("password");

		System.out.println(username + " " + password);

		if(LoginService.matchUsernamePassword(username, password)) {
			resp.sendRedirect("dashboard");
		}
			/*HttpSession s = req.getSession(false);
			if (s != null) {
				s.invalidate();

			}
			s = req.getSession();
			s.setAttribute("user", username);
			s.setMaxInactiveInterval(1000);
			System.out.println(s);*/
			
		 else {
			resp.getWriter().write("Invalid username or password");
		}

	}
}
