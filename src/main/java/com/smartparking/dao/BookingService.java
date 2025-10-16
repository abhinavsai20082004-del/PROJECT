package com.smartparking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.smartparking.models.Booking;
import com.smartparking.util.DBConnectionUtil;

public class BookingService {

    // Book a slot
    public boolean bookSlot(Booking booking) throws Exception {
        // Check if slot is free in requested time
        List<Integer> conflicts = getBookedSlotIdsForTimeRange(booking.getFromTime(), booking.getToTime());
        if (conflicts.contains(booking.getSlotId())) {
            return false; // slot already booked
        }

        String sql = "INSERT INTO SP_BOOKINGS (ID, USER_ID, SLOT_ID, FROM_TIME, TO_TIME) " +
                     "VALUES (SP_BOOKING_SEQ.NEXTVAL, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getSlotId());
            ps.setTimestamp(3, booking.getFromTime());
            ps.setTimestamp(4, booking.getToTime());
            boolean booked = ps.executeUpdate() > 0;

            if (booked) {
                new ParkingSlotService().updateSlotStatus(booking.getSlotId(), "Occupied");
            }
            return booked;
        }
    }

    // Get booked slot IDs in a time range
    public List<Integer> getBookedSlotIdsForTimeRange(Timestamp fromTime, Timestamp toTime) throws Exception {
        List<Integer> bookedIds = new ArrayList<>();
        String sql = "SELECT SLOT_ID FROM SP_BOOKINGS WHERE (FROM_TIME < ? AND TO_TIME > ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, toTime);
            ps.setTimestamp(2, fromTime);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) bookedIds.add(rs.getInt("SLOT_ID"));
            }
        }
        return bookedIds;
    }

    // Cancel booking
    public boolean cancelBooking(int bookingId, int userId) throws Exception {
        // Get slot ID first
        int slotId = getSlotIdByBooking(bookingId);

        String sql = "DELETE FROM SP_BOOKINGS WHERE ID=? AND USER_ID=?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            ps.setInt(2, userId);
            boolean deleted = ps.executeUpdate() > 0;

            if (deleted) {
                new ParkingSlotService().updateSlotStatus(slotId, "Available");
            }
            return deleted;
        }
    }

    // Helper to get slot ID by booking
    public int getSlotIdByBooking(int bookingId) throws Exception {
        String sql = "SELECT SLOT_ID FROM SP_BOOKINGS WHERE ID=?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookingId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("SLOT_ID");
            }
        }
        return -1; // not found
    }

    // Get bookings by user
    public List<com.smartparking.models.Booking> getBookingsByUser(int userId) throws Exception {
        List<com.smartparking.models.Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.ID, b.USER_ID, b.SLOT_ID, b.FROM_TIME, b.TO_TIME, " +
                     "s.SLOT_CODE, l.NAME AS LOT_NAME " +
                     "FROM SP_BOOKINGS b " +
                     "JOIN SP_PARKING_SLOT s ON b.SLOT_ID = s.ID " +
                     "JOIN SP_PARKING_LOTS l ON s.LOT_ID = l.ID " +
                     "WHERE b.USER_ID=? ORDER BY b.FROM_TIME DESC";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    com.smartparking.models.Booking b = new com.smartparking.models.Booking();
                    b.setId(rs.getInt("ID"));
                    b.setUserId(rs.getInt("USER_ID"));
                    b.setSlotId(rs.getInt("SLOT_ID"));
                    b.setFromTime(rs.getTimestamp("FROM_TIME"));
                    b.setToTime(rs.getTimestamp("TO_TIME"));
                    b.setSlotCode(rs.getString("SLOT_CODE"));
                    b.setLotName(rs.getString("LOT_NAME"));
                    bookings.add(b);
                }
            }
        }
        return bookings;
    }
}
