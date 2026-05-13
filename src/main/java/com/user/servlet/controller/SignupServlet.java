package com.user.servlet.controller;

import java.io.IOException;

import com.user.dao.UserDAO;
import com.user.model.User;
import com.user.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id = req.getParameter("id");
		String username = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String age = req.getParameter("age");
		String created = req.getLocalAddr();

		User user = new User();
		
		user.setName(username);
		user.setEmail(email);
		user.setPasswordHash(password);
		user.setAge(Integer.parseInt(age));

		UserService us = new UserService();
		us.registerUser(user);
		UserService.test();
		resp.sendRedirect("login.jsp");

	}
}
