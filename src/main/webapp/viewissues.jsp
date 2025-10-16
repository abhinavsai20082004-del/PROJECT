<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.smartparking.models.Issue"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<div class="container card">
    <h2>All Reported Issues</h2>
    <link rel="stylesheet" type="text/css" href="css/smartparking.css">

    <c:if test="${not empty success}">
        <div class="success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <table>
        <tr>
            <th>ID</th>
            <th>User</th>
            <th>Title</th>
            <th>Description</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <c:forEach var="issue" items="${issues}">
            <tr>
                <td>${issue.id}</td>
                <td>${issue.userName}</td>
                <td>${issue.title}</td>
                <td>${issue.description}</td>
                <td>${issue.status}</td>
                <td>
                    <c:if test="${issue.status == 'Pending'}">
                        <form action="UpdateIssueServlet" method="post" style="display:inline;">
                            <input type="hidden" name="issueId" value="${issue.id}">
                            <input type="hidden" name="status" value="Resolved">
                            <button type="submit" class="btn">Mark Resolved</button>
                        </form>
                    </c:if>
                    <c:if test="${issue.status != 'Pending'}">
                        <span class="text-muted">No action</span>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>

<%@ include file="footer.jsp" %>
