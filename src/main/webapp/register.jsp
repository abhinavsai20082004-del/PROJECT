<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - SmartParking</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>Register</h2>
    <form action="RegisterServlet" method="post">
        <label>Name:</label>
        <input type="text" name="name" required>
        <label>Email:</label>
        <input type="text" name="email" required>
        <label>Password:</label>
        <input type="password" name="password" required>
        <button type="submit" class="btn">Register</button>
    </form>
    <c:if test="${not empty message}">
        <p style="color:red;">${message}</p>
    </c:if>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
