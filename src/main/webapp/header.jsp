<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    // Prevent browser caching
    response.setHeader("Cache-Control","no-cache, no-store, must-revalidate"); 
    response.setHeader("Pragma","no-cache"); 
    response.setDateHeader("Expires", 0); 

    // Get the current page
    String currentPage = request.getRequestURI();

    // List of public pages (no session required)
    boolean isPublicPage = currentPage.endsWith("login.jsp") ||
                           currentPage.endsWith("register.jsp") ||
                           currentPage.endsWith("contact.jsp");

    // Session validation: redirect only if not public page
    if(!isPublicPage && session.getAttribute("user") == null){
        response.sendRedirect("login.jsp?error=Session expired. Please login again.");
        return;
    }
%>

<style type="text/css">
img {
  border-radius: 10px;
}

.brand {
  display: flex;
  align-items: center;
}

.brand-text {
  display: flex;
  flex-direction: column;
  margin-left: 10px;
}

.brand-title {
  font-size: 24px;
  font-weight: bold;
  color: black;
}

.brand-slogan {
  font-size: 14px;
  color: #FFD700; /* Yellow */
  font-style: italic;
}
</style>

<div class="topbar">
    <div class="brand">
        <img src="images/logo.png" height="100px" width="160px" alt="logo"/>
        <div class="brand-text">
            <div class="brand-title">EASY PARK</div>
            <div class="brand-slogan">Simple Parking, Perfect Spot</div>
        </div>
    </div>
    <nav>
        <c:choose>
            <c:when test="${sessionScope.user != null}">
                <c:if test="${sessionScope.user.role == 'admin'}">
                    <a href="adminDashboard.jsp">Dashboard</a>
                    <a href="AddLotServlet">Add Lot</a>
                    <a href="AddSlotServlet">Add Slot</a>
                    <a href="ViewIssuesServlet">View Issues</a>
                </c:if>
                <c:if test="${sessionScope.user.role != 'admin'}">
                    <a href="userDashboard.jsp">Dashboard</a>
                    <a href="BookSlotServlet">Book Slot</a>
                    <a href="ViewBookingsServlet">My Bookings</a>
                    <a href="reportissue.jsp">Report Issue</a>
                </c:if>
                <a href="logout.jsp">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="login.jsp">Login</a>
                <a href="register.jsp">Register</a>
                <a href="contact.jsp">Contact</a>
            </c:otherwise>
        </c:choose>
    </nav>
</div>
