package com.smartparking.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.ParkingLotService;
import com.smartparking.dao.ParkingSlotService;
import com.smartparking.models.ParkingLot;
import com.smartparking.models.ParkingSlot;

@WebServlet("/AddSlotServlet")
public class AddSlotServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            // Load lots for the dropdown
            List<ParkingLot> lots = new ParkingLotService().getAllLots();
            req.setAttribute("lots", lots);
            // Forward to JSP form
            req.getRequestDispatcher("addslot.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error loading lots", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int lotId = Integer.parseInt(req.getParameter("lotId"));
            String slotCode = req.getParameter("slotCode");
            String type = req.getParameter("type");
            if (type == null || type.isEmpty()) type = "General";

            ParkingSlot slot = new ParkingSlot();
            slot.setLotId(lotId);
            slot.setSlotCode(slotCode);
            slot.setType(type);
            slot.setStatus("Available");

            ParkingSlotService pss = new ParkingSlotService();
            boolean added = pss.addSlot(slot);

            req.setAttribute("message", added ? "✅ Slot added!" : "❌ Slot exists!");
            List<ParkingLot> lots = new ParkingLotService().getAllLots();
            req.setAttribute("lots", lots);
            req.getRequestDispatcher("addslot.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException("Error adding slot", e);
        }
    }
}
