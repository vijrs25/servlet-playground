package com.user.servlet.controller;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthFilter implements Filter {

	@Override
	public void doFilter(ServletRequest arg0, ServletResponse arg1, FilterChain chain)
			throws IOException, ServletException {
		String Class = "AuthFIlter.doFIlter()";
		System.out.println("Enter: " + Class);

		HttpServletRequest request = (HttpServletRequest) arg0;
		HttpServletResponse response = (HttpServletResponse) arg1;

		HttpSession session = request.getSession(false);

		String uri = request.getRequestURI();
		StringBuffer url = request.getRequestURL();

		//System.out.println("URI: " + uri + " URL: " + url);

		if (uri.contains("login.jsp") || uri.contains("signup") || uri.contains("dashboard") || uri.contains("login") || uri.contains("logout")) {
			chain.doFilter(request, response);
			return;
		}

		if (session != null && session.getAttribute("user") != null) {
			System.out.println("Enter: " + Class);
			chain.doFilter(request, response);
			return;
		} else {
			response.sendRedirect("login.jsp");
		}

	}

}
