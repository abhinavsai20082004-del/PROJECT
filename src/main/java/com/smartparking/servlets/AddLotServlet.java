package com.smartparking.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.ParkingLotService;
import com.smartparking.models.ParkingLot;

@WebServlet("/AddLotServlet")
public class AddLotServlet extends HttpServlet {

    // Handles GET request: show Add Lot form
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            // Optional: load existing lots if needed
            ParkingLotService pls = new ParkingLotService();
            List<ParkingLot> lots = pls.getAllLots();
            req.setAttribute("lots", lots);

            // Forward to JSP
            req.getRequestDispatcher("addlot.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error loading Add Lot page", e);
        }
    }

    // Handles POST request: process form submission
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String name = req.getParameter("name");
            String address = req.getParameter("address");
            int capacity = Integer.parseInt(req.getParameter("capacity"));

            ParkingLot lot = new ParkingLot();
            lot.setName(name);
            lot.setAddress(address);
            lot.setCapacity(capacity);

            ParkingLotService pls = new ParkingLotService();
            if (pls.isLotNameExists(name)) {
                req.setAttribute("error", "❌ Lot already exists!");
            } else {
                boolean added = pls.addLot(lot);
                req.setAttribute("message", added ? "✅ Lot added!" : "❌ Failed to add lot");
            }

            req.getRequestDispatcher("addlot.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error adding lot", e);
        }
    }
}
