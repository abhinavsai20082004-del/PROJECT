<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jsp" %>

<div class="container card">
  <h2>Parking Slots</h2>

  <!-- Admin View -->
  <c:if test="${sessionScope.user.role == 'admin'}">
    <table>
      <thead>
        <tr>
          <th>Lot Name</th>
          <th>Slot Code</th>
          <th>Type</th>
          <th>Status</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="slot" items="${slots}">
          <tr>
            <td>${slot.lotName}</td>
            <td>${slot.slotCode}</td>
            <td>${slot.type}</td>
            <td>${slot.status}</td>
            <td>
              <a href="UpdateSlotStatusServlet?slotId=${slot.id}&status=Available" class="btn">Mark Available</a>
              <a href="UpdateSlotStatusServlet?slotId=${slot.id}&status=Occupied" class="btn-alt">Mark Occupied</a>
              <a href="DeleteSlotServlet?slotId=${slot.id}" class="btn-alt">Delete</a>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </c:if>

  <!-- User View -->
  <c:if test="${sessionScope.user.role != 'admin'}">
    <table>
      <thead>
        <tr>
          <th>Lot Name</th>
          <th>Slot Code</th>
          <th>Type</th>
          <th>Status</th>
          <th>Action</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="slot" items="${slots}">
          <tr>
            <td>${slot.lotName}</td>
            <td>${slot.slotCode}</td>
            <td>${slot.type}</td>
            <td>${slot.status}</td>
            <td>
              <c:if test="${slot.status == 'Available'}">
                <a href="bookslot.jsp?slotId=${slot.id}" class="btn">Book</a>
              </c:if>
              <c:if test="${slot.status != 'Available'}">
                <span class="status-cancel">Occupied</span>
              </c:if>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </c:if>

</div>

<%@ include file="footer.jsp" %>
