package com.smartparking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.smartparking.models.ParkingSlot;
import com.smartparking.util.DBConnectionUtil;

public class ParkingSlotService {

    // Add new slot
    public boolean addSlot(ParkingSlot slot) throws Exception {
        if (isSlotCodeExists(slot.getLotId(), slot.getSlotCode())) return false;

        String sql = "INSERT INTO SP_PARKING_SLOT (ID, LOT_ID, SLOT_CODE, TYPE, STATUS) " +
                     "VALUES (SP_PARKING_SLOT_SEQ.NEXTVAL, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, slot.getLotId());
            ps.setString(2, slot.getSlotCode());
            ps.setString(3, slot.getType());
            ps.setString(4, slot.getStatus());
            return ps.executeUpdate() > 0;
        }
    }

    // Check duplicate slot code in same lot
    public boolean isSlotCodeExists(int lotId, String slotCode) throws Exception {
        String sql = "SELECT COUNT(*) AS COUNT FROM SP_PARKING_SLOT WHERE LOT_ID=? AND UPPER(SLOT_CODE)=UPPER(?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lotId);
            ps.setString(2, slotCode);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt("COUNT") > 0;
            }
        }
    }

    // Update slot status
    public boolean updateSlotStatus(int slotId, String status) throws Exception {
        String sql = "UPDATE SP_PARKING_SLOT SET STATUS=? WHERE ID=?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, slotId);
            return ps.executeUpdate() > 0;
        }
    }

    // Release expired slots
    public void releaseExpiredSlots() throws Exception {
        String sql = "UPDATE SP_PARKING_SLOT SET STATUS='Available' WHERE STATUS='Occupied' AND ID IN " +
                     "(SELECT SLOT_ID FROM SP_BOOKINGS WHERE TO_TIME <= ?)";
        Timestamp now = new Timestamp(System.currentTimeMillis());
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, now);
            ps.executeUpdate();
        }
    }

    // Fetch available slots considering current bookings
    public List<ParkingSlot> getAvailableSlots() throws Exception {
        releaseExpiredSlots();
        List<ParkingSlot> slots = new ArrayList<>();
        String sql = "SELECT s.ID, s.LOT_ID, s.SLOT_CODE, s.TYPE, s.STATUS, l.NAME AS LOT_NAME " +
                     "FROM SP_PARKING_SLOT s " +
                     "JOIN SP_PARKING_LOTS l ON s.LOT_ID = l.ID " +
                     "WHERE s.STATUS='Available' " +
                     "ORDER BY l.NAME, s.SLOT_CODE";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ParkingSlot slot = new ParkingSlot();
                slot.setId(rs.getInt("ID"));
                slot.setLotId(rs.getInt("LOT_ID"));
                slot.setSlotCode(rs.getString("SLOT_CODE"));
                slot.setType(rs.getString("TYPE"));
                slot.setStatus(rs.getString("STATUS"));
                slot.setLotName(rs.getString("LOT_NAME"));
                slots.add(slot);
            }
        }
        return slots;
    }
}
