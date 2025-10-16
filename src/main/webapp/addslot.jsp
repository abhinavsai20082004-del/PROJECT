<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Parking Slot - Admin</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>Add Parking Slot</h2>
    <form action="AddSlotServlet" method="post">
        <label>Select Lot:</label>
        <select name="lotId" required>
            <c:forEach var="lot" items="${lots}">
                <option value="${lot.id}">${lot.name}</option>
            </c:forEach>
        </select>

        <label>Slot Code:</label>
        <input type="text" name="slotCode" required>

        <label>Type:</label>
        <input type="text" name="type" placeholder="General, Compact, etc.">

        <label>Status:</label>
        <select name="status">
            <option value="Available">Available</option>
            <option value="Booked">Booked</option>
        </select>

        <button type="submit" class="btn">Add Slot</button>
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
