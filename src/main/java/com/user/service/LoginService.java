package com.user.service;

import com.user.dao.UserDAO;
import com.user.model.User;

import jakarta.servlet.http.HttpServlet;

@SuppressWarnings("serial")
public class LoginService extends HttpServlet {
	 public static boolean matchUsernamePassword(String username, String password) {
		 User user =  UserDAO.findByUsername(username);
		 System.out.println(user.getName());
		 System.out.println(user.getPasswordHash());
		 System.out.println(password);
		 if(user.getPasswordHash().equals(password )) {
			 
			 return true;
		 }
		 return false;
	 }
	 

}
