package com.user.service;

import com.user.dao.UserDAO;
import com.user.model.User;

public class UserService {

	UserDAO dao = new UserDAO();

	@SuppressWarnings("unused")
	public void registerUser(User user) {

		// 🔹 validation
		if (user.getEmail() == null || user.getEmail().isEmpty()) {
			throw new RuntimeException("Email required");
		}

		if (user.getPasswordHash().length() < 6) {
			throw new RuntimeException("Password too short");
		}

		dao.saveUser(user);
	}

	// 🔹 LOGIN
	public User loginUser(String username, String password) {

		User user = dao.findByUsername(username);

		if (user == null) {
			return null; // user not found
		}

		// ⚠️ Abhi simple compare kar rahe hain
		// Later BCrypt use karna
		if (!user.getPasswordHash().equals(password)) {
			return null; // wrong password
		}

		return user;
	}

	public static void test() {
		System.out.println("static call");
	}
}
