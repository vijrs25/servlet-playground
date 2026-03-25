<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
<%
    String user = (String) session.getAttribute("user");

    if(user == null) {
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

<h2>Welcome <%= user %></h2>

<form action="logout" method="post">
    <button type="submit">Logout</button>
</form>


</body>
</html>