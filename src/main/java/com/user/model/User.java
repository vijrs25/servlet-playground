package com.user.model;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class User {
	private int id;
	private String name;
	private String email;
	private String passwordHash;
	private int age;
	private String status;
	private Timestamp lastSeen;
	private String createdAt;
	private Timestamp updatedAt;
	private boolean isActive;
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPasswordHash() {
		return passwordHash;
	}
	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}
	public String isStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Timestamp getLastSeen() {
		return lastSeen;
	}
	public void setLastSeen(Timestamp timestamp) {
		this.lastSeen = timestamp;
	}
	public String getCreatedAt() {
		return this.createdAt;
	}
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}
	public Timestamp getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(Timestamp timestamp) {
		this.updatedAt = timestamp;
	}
	public boolean getIsActive() {
		return isActive;
	}
	public void setIsActive(boolean b) {
		this.isActive = b;
	}
	public User(int id, int age,  String name, String email, String passwordHash, String status, Timestamp lastSeen,
			String createdAt, Timestamp updatedAt, boolean isActive) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.age = age;
		this.passwordHash = passwordHash;
		this.status = status;
		this.lastSeen = lastSeen;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.isActive = isActive;
	}
	
	public User() {
		System.out.println("User");
	}
}
