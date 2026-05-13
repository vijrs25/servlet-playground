<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ page import="com.user.model.User" %>
<%

User user = (User)session.getAttribute("user");

if (user == null) {
	response.sendRedirect("login.jsp");
	return;
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>dashboard</title>
</head>
<body>

	<h2>
		Welcome
		<%=user%></h2>
	<h3>User Details</h3>
	<p>
		Name:
		<%=user.getName()%></p>
	<p>
		Email:
		<%=user.getEmail()%></p>
	<p>
		Age:
		<%=user.getAge()%></p>
		<p>
		Created:
		<%=user.getCreatedAt()%></p>
		
	<form action="">here is one form</form>
	<form action="logout" method="get">
		<button type="submit">Logout</button>
	</form>


</body>
</html>