package com.user.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.user.model.User;
import com.user.util.DbConnector;

public class UserDAO {

	public void saveUser(User user) {
		try {
			Connection conn = DbConnector.getConnection();

			String sql = "INSERT INTO users (id, name, email, password_hash, created_at, age) VALUES (?, ?, ?, ?, ?, ?)";

			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setLong(1, user.getId());
			ps.setString(2, user.getName());
			ps.setString(3, user.getEmail());
			ps.setString(4, user.getPasswordHash());
			ps.setString(5, user.getCreatedAt());
			ps.setLong(6, user.getAge());

			ps.executeUpdate();

			System.out.println("User Saved Successfully ✅");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static User findByUsername(String username) {
		
		User user = null;
		String sql = "SELECT * FROM users WHERE name = ?";

		try (Connection conn = DbConnector.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				user = new User();

				user.setId(rs.getInt("id"));
				user.setName(rs.getString("name"));
				user.setEmail(rs.getString("email"));
				user.setPasswordHash(rs.getString("password_hash"));
				user.setStatus(rs.getString("status"));
				user.setLastSeen(rs.getTimestamp("last_seen"));
				user.setCreatedAt(rs.getString("created_at"));
				user.setUpdatedAt(rs.getTimestamp("updated_at"));
				user.setIsActive(rs.getBoolean("is_active"));
				user.setAge(rs.getInt("age"));
				
				System.out.println("DB hit :"+user.getCreatedAt());
			}
		} catch (Exception e) {
			e.printStackTrace();

		}

		return user;
	}
}
