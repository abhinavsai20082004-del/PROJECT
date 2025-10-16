<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>Report an Issue</h2>
    <link rel="stylesheet" type="text/css" href="css/smartparking.css">

    <c:if test="${not empty success}">
        <div class="success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="ReportIssueServlet" method="post">
        <input type="hidden" name="userId" value="${sessionScope.user.id}">
        <label>Title:</label>
        <input type="text" name="title" required>
        <label>Description:</label>
        <textarea name="description" rows="5" required></textarea>
        <button type="submit" class="btn">Submit</button>
    </form>
</div>

<%@ include file="footer.jsp" %>
