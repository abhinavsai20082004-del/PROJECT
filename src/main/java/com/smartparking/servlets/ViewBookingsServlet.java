package com.smartparking.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.smartparking.dao.BookingService;
import com.smartparking.models.Booking;
import com.smartparking.models.User;

@WebServlet("/ViewBookingsServlet")
public class ViewBookingsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            User user = (User) session.getAttribute("user");
            if (user == null) throw new ServletException("User not logged in.");

            BookingService bs = new BookingService();
            List<Booking> bookings = bs.getBookingsByUser(user.getId());

            req.setAttribute("bookings", bookings);
            req.getRequestDispatcher("viewbookings.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error loading bookings", e);
        }
    }
}
