package com.smartparking.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.smartparking.dao.BookingService;
import com.smartparking.models.User;

@WebServlet("/CancelBookingServlet")
public class CancelBookingServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            User user = (User) session.getAttribute("user");
            if (user == null) throw new ServletException("User not logged in.");

            int bookingId = Integer.parseInt(req.getParameter("bookingId"));
            BookingService bs = new BookingService();
            boolean cancelled = bs.cancelBooking(bookingId, user.getId());

            if (!cancelled) {
                req.setAttribute("error", "❌ Failed to cancel booking.");
            }
            resp.sendRedirect("viewbookings.jsp");
        } catch (Exception e) {
            throw new ServletException("Error cancelling booking", e);
        }
    }
}
