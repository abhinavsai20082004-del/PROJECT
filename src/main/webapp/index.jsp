<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>SmartParking - Home</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card hero">
    <div class="intro">
        <h1>Welcome to SmartParking</h1>
        <p>Book parking slots easily, report issues, and manage your parking efficiently.</p>
        <a href="login.jsp" class="btn">Login</a>
        <a href="register.jsp" class="btn">Register</a>
    </div>
    <img src="${pageContext.request.contextPath}/images/parking.png" alt="Parking" style="max-width:300px;">
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
