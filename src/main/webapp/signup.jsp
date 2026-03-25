<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>signup Page</title>
</head>
<body>

    <h2>Signup Page</h2>

    <form action="signup" method="post">

        <label>ID:</label><br>
        <input type="text" name="id" required><br><br>

        <label>Username:</label><br>
        <input type="text" name="name" required><br><br>

        <label>Email:</label><br>
        <input type="email" name="email" required><br><br>

        <label>Password:</label><br>
        <input type="password" name="password" required><br><br>

        <label>Age:</label><br>
        <input type="number" name="age" required><br><br>

        <input type="submit" value="Signup">

    </form>

</body>
</html>