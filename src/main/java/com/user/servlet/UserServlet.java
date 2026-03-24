package com.user.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.user.dao.UserDAO;
import com.user.model.User;

public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDAO dao = new UserDAO();

	// 👉 POST → Add user
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String name = req.getParameter("name");
		String email = req.getParameter("email");

		User user = new User(dao.getAllUsers().size() + 1, name, email);
		dao.addUser(user);
		System.out.println("do post " + " User " + name + " email " + email);
		resp.getWriter().write("User Added Successfully"+ email+" email");
	}

	// 👉 GET → Get users
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		PrintWriter out = resp.getWriter();
		System.out.println("do get");
		System.out.println(req.getCharacterEncoding());
		System.out.println(req.getProtocol());
		System.out.println(req.getLocale());
		for (User user : dao.getAllUsers()) {
			out.println(user.getId() + " " + user.getName() + " " + user.getEmail());
		}
	}
}
