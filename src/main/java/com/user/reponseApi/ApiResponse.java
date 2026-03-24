package com.user.reponseApi;

import com.user.model.User;

public class ApiResponse<T> {

	public int status;
	public String message;
	public T data;
	public String error;
	
	public ApiResponse() {
		
	}
	
}
