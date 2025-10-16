package com.smartparking.servlets;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.BookingService;
import com.smartparking.dao.ParkingSlotService;
import com.smartparking.models.Booking;
import com.smartparking.models.ParkingSlot;

@WebServlet("/BookSlotServlet")
public class BookSlotServlet extends HttpServlet {

    // Handle GET request: load available slots
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            ParkingSlotService pss = new ParkingSlotService();
            List<ParkingSlot> availableSlots = pss.getAvailableSlots();
            req.setAttribute("availableSlots", availableSlots);
            req.getRequestDispatcher("bookslot.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error loading booking page", e);
        }
    }

    // Handle POST request: submit booking
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(req.getParameter("userId"));
            int slotId = Integer.parseInt(req.getParameter("slotId"));
            String fromTimeStr = req.getParameter("fromTime");
            String toTimeStr = req.getParameter("toTime");

            // Convert datetime-local format "yyyy-MM-ddTHH:mm" to Timestamp
            Timestamp fromTime = Timestamp.valueOf(fromTimeStr.replace("T", " ") + ":00");
            Timestamp toTime = Timestamp.valueOf(toTimeStr.replace("T", " ") + ":00");

            Booking booking = new Booking();
            booking.setUserId(userId);
            booking.setSlotId(slotId);
            booking.setFromTime(fromTime);
            booking.setToTime(toTime);

            BookingService bs = new BookingService();
            boolean booked = bs.bookSlot(booking);

            req.setAttribute("message", booked ? "✅ Slot booked!" : "❌ Failed to book slot");
            // Refresh available slots after booking
            req.setAttribute("availableSlots", new ParkingSlotService().getAvailableSlots());
            req.getRequestDispatcher("bookslot.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException("Error booking slot", e);
        }
    }
}
