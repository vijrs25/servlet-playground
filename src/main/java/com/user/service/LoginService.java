package com.user.service;

import com.user.dao.UserDAO;
import com.user.model.User;
import com.user.util.CacheService;

public class LoginService {

	private static final CacheService<User> cache = new CacheService<>();

	public static User matchUsernamePassword(String username, String password) {
		String cacheKey = "user:" + username.trim().toLowerCase();

		System.out.println("Cache object hashcode: " + cache.hashCode());
		System.out.println("Cache size before get: " + cache.size());

		User cachedUser = cache.get(cacheKey);
		if (cachedUser != null) {
			if (cachedUser.getPasswordHash().equals(password)) {
				System.out.println("return cached User");
				return cachedUser;
			}
		}
		

		User user = UserDAO.findByUsername(username);

		if (user != null && user.getPasswordHash().equals(password)) {
			cache.put(cacheKey, user, 300000);
			System.out.println("Cache size after put: " + cache.size());
			System.out.println("return User from DB and stored in cache user value"+user);
			
			cache.listAllEnteries();
			return user;
		}
		
      

		return null;
	}
}
