package com.user.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.user.dao.UserDAO;
import com.user.model.User;
import com.user.reponseApi.ApiResponse;

public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDAO dao = new UserDAO();

	@Override
	public void init() throws ServletException {
		System.out.println("servlet started");
		super.init();
	}

	// POST → Add user
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		PrintWriter pr = resp.getWriter();
		String name = req.getParameter("name");
		String email = req.getParameter("email");

		User user = new User(dao.getAllUsers().size() + 1, name, email);
		dao.addUser(user);
		System.out.println("do post " + " User " + name + " email " + email);
		pr.write("User Added Successfully" + email + " email");
		ApiResponse<User> ap = new ApiResponse<>();
		
		ap.status =  resp.getStatus(); 
		ap.message = "message recieved sucessfully";
		ap.data = user;
		ap.error = ap.status == 200 ? "No Error" : Integer.toString(ap.status) + " Error";
		ObjectMapper m = new ObjectMapper();
		String json = m.writeValueAsString(ap);
		pr.write(json);
	}

	//  GET → Get users
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("do get");
		System.out.println(req.getCharacterEncoding());
		System.out.println(req.getProtocol());
		System.out.println(req.getLocale());

		ApiResponse<List<User>> ap = new ApiResponse<>();
		ap.status = resp.getStatus();
		ap.message = (resp.getStatus() == 200) ? " Get user list: success" : "Get user list: Failed";
		ap.data = dao.getAllUsers();
		ap.error = ap.status == 200 ? "No Error" : Integer.toString(ap.status) + " Error";

		
		PrintWriter out = resp.getWriter();
		out.println("this is vijay servlet response");
		ObjectMapper m = new ObjectMapper();
		String json = m.writeValueAsString(ap);
		System.out.println(json);
		out.write("{\"status\":200,\"message\":\" Get user list: success\",\"data\":[],\"error\":\"No Error\"}");

	}

	@Override
	public void destroy() {
		System.out.println("servlet Ended");
		super.destroy();
	}
}
