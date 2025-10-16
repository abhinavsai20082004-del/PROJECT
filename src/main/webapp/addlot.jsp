<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Parking Lot - Admin</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>Add Parking Lot</h2>
    <form action="AddLotServlet" method="post">
        <label>Lot Name:</label>
        <input type="text" name="name" required>
        <label>Address:</label>
        <input type="text" name="address" required>
        <label>Capacity:</label>
        <input type="number" name="capacity" min="1" required>
        <button type="submit" class="btn">Add Lot</button>
    </form>

    <c:if test="${not empty message}">
        <p style="color:green; margin-top:10px;">${message}</p>
    </c:if>
    <c:if test="${not empty error}">
        <p style="color:red; margin-top:10px;">${error}</p>
    </c:if>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
