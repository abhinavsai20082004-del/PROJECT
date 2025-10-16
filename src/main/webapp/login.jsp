<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - SmartParking</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card">
    <!-- Logo -->
    <div style="text-align:center; margin-bottom:15px;">
    </div>

    <h2>Login</h2>

    <!-- Show messages -->
    <c:if test="${not empty param.message}">
        <p style="color:red; text-align:center;">${param.message}</p>
    </c:if>
    <c:if test="${not empty message}">
        <p style="color:red; text-align:center;">${message}</p>
    </c:if>
    <c:if test="${not empty param.success}">
        <p style="color:green; text-align:center;">${param.success}</p>
    </c:if>

    <form action="LoginServlet" method="post">
        <label>Email:</label>
        <input type="text" name="email" required>

        <label>Password:</label>
        <input type="password" name="password" required>

        <button type="submit" class="btn">Login</button>
    </form>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
