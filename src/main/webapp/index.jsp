<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String user = (String) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; padding-top: 50px; background: #eef2f3; }
        .box { background: white; width: 400px; margin: auto; padding: 30px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); }
        a.logout { display: inline-block; margin-top: 20px; padding: 8px 16px; background: #dc3545; color: white; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
<div class="box">
    <h1>Welcome, <%= user %>!</h1>
    <p>You have successfully logged in to the Student Management System.</p>
    <a href="login.html" class="logout" onclick="sessionStorage.clear();">Logout</a>
</div>
</body>
</html>