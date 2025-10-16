package com.smartparking.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.ParkingSlotService;
import com.smartparking.models.ParkingSlot;

@WebServlet("/ViewSlotsServlet")
public class ViewSlotsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            ParkingSlotService pss = new ParkingSlotService();

            // get all slots (expired ones auto-release)
            List<ParkingSlot> slots = pss.getAvailableSlots(); 
            req.setAttribute("slots", slots);

            req.getRequestDispatcher("viewslots.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error loading slots", e);
        }
    }
}
