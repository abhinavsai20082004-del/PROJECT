<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.smartparking.models.ParkingSlot" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Book Slot - SmartParking</title>
    <link rel="stylesheet" type="text/css" href="css/smartparking.css">
    <style>
        .error { color: red; margin-bottom: 10px; }
    </style>
</head>
<body>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>Book a Parking Slot</h2>

    <c:if test="${not empty message}">
        <div style="color:green; margin-bottom:10px;">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form id="bookingForm" action="BookSlotServlet" method="post">
        <input type="hidden" name="userId" value="${sessionScope.user.id}">
        
        <label>Select Slot:</label>
        <select name="slotId" required>
            <c:forEach var="slot" items="${availableSlots}">
                <option value="${slot.id}">
                    ${slot.lotName} - ${slot.slotCode} (${slot.type})
                </option>
            </c:forEach>
        </select>

        <label>From Time:</label>
        <input type="datetime-local" id="fromTime" name="fromTime" required>

        <label>To Time:</label>
        <input type="datetime-local" id="toTime" name="toTime" required>

        <div id="errorMsg" class="error" style="display:none;"></div>

        <button type="submit" class="btn">Book Slot</button>
    </form>
</div>

<%@ include file="footer.jsp" %>

<script>
const bookingForm = document.getElementById('bookingForm');
const fromInput = document.getElementById('fromTime');
const toInput = document.getElementById('toTime');
const errorMsg = document.getElementById('errorMsg');

// Set minimum datetime to current time
function setMinDateTime() {
    const now = new Date();
    now.setMinutes(now.getMinutes() - now.getTimezoneOffset());
    const currentDateTime = now.toISOString().slice(0, 16);
    fromInput.min = currentDateTime;
    toInput.min = currentDateTime;
}
setMinDateTime();

// Update min of toTime when fromTime changes
fromInput.addEventListener('change', () => {
    toInput.min = fromInput.value;
});

// Validate form before submitting
bookingForm.addEventListener('submit', function(event){
    const startTime = new Date(fromInput.value);
    const endTime = new Date(toInput.value);

    errorMsg.style.display = "none";
    errorMsg.textContent = "";

    if(endTime <= startTime){
        errorMsg.textContent = "End time must be after the start time.";
        errorMsg.style.display = "block";
        event.preventDefault();
        return;
    }
});
</script>
</body>
</html>
