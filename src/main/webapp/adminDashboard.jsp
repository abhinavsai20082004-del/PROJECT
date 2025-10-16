<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - SmartParking</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="dashboard container">
    <h2>Welcome Admin, ${sessionScope.user.name}</h2>
    <ul class="dashboard-links">
        <li><a href="addlot.jsp">Add Lot</a></li>
        <li><a href="AddSlotServlet">Add Slot</a></li>
        <li><a href="ViewIssuesServlet">View Issues</a></li>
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
