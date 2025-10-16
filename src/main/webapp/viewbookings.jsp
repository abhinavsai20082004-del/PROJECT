<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.smartparking.models.Booking"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Bookings</title>
    <link rel="stylesheet" type="text/css" href="css/smartparking.css">
    <style>
        .error { color: red; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 10px; border: 1px solid #ccc; text-align: left; }
        th { background-color: #f2f2f2; }
        .btn-red { background-color: #e74c3c; color: white; padding: 5px 10px; border: none; cursor: pointer; }
    </style>
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>My Bookings</h2>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <table>
        <thead>
            <tr>
                <th>Lot Name</th>
                <th>Slot Code</th>
                <th>From</th>
                <th>To</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="b" items="${bookings}">
                <tr>
                    <td>${b.lotName}</td>
                    <td>${b.slotCode}</td>
                    <td>${b.fromTime}</td>
                    <td>${b.toTime}</td>
                    <td>
                        <form action="CancelBookingServlet" method="post" style="display:inline;">
                            <input type="hidden" name="bookingId" value="${b.id}">
                            <button type="submit" class="btn-red">Cancel</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
