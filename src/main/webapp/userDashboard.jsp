<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard - SmartParking</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="dashboard container">
    <h2>Welcome, ${sessionScope.user.name}</h2>
    <ul class="dashboard-links">
        <li><a href="BookSlotServlet">Book Slot</a></li>
        <li><a href="ViewBookingsServlet">My Bookings</a></li>
        <li><a href="reportissue.jsp">Report Issue</a></li>
    </ul>

    <c:if test="${not empty success}">
        <div class="success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
