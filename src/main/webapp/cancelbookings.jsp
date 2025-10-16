<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.smartparking.models.Booking"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cancel Bookings - SmartParking</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/smartparking.css">
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>Cancel Bookings</h2>
    <table>
        <tr>
            <th>Lot Name</th>
            <th>Slot Code</th>
            <th>Status</th>
            <th>Booking Time</th>
            <th>Action</th>
        </tr>
        <c:forEach var="b" items="${userBookings}">
            <tr>
                <td>${b.lotName}</td>
                <td>${b.slotCode}</td>
                <td class="status-${b.status.toLowerCase()}">${b.status}</td>
                <td>${b.bookingTime}</td>
                <td>
                    <form action="CancelBookingServlet" method="post">
                        <input type="hidden" name="bookingId" value="${b.id}">
                        <button type="submit" class="btn btn-alt">Cancel</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>
