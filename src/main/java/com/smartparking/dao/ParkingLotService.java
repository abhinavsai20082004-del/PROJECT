package com.smartparking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.smartparking.models.ParkingLot;
import com.smartparking.util.DBConnectionUtil;

public class ParkingLotService {

    // Add new parking lot
    public boolean addLot(ParkingLot lot) throws Exception {
        // Check if lot name exists
        if (isLotNameExists(lot.getName())) return false;

        String sql = "INSERT INTO SP_PARKING_LOTS (ID, NAME, ADDRESS, CAPACITY) " +
                     "VALUES (SP_PARKING_LOT_SEQ.NEXTVAL, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, lot.getName());
            ps.setString(2, lot.getAddress());
            ps.setInt(3, lot.getCapacity());
            return ps.executeUpdate() > 0;
        }
    }

    // Check duplicate lot name
    public boolean isLotNameExists(String name) throws Exception {
        String sql = "SELECT COUNT(*) AS COUNT FROM SP_PARKING_LOTS WHERE UPPER(NAME)=UPPER(?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt("COUNT") > 0;
            }
        }
    }

    // Get all lots
    public List<ParkingLot> getAllLots() throws Exception {
        List<ParkingLot> lots = new ArrayList<>();
        String sql = "SELECT ID, NAME, ADDRESS, CAPACITY FROM SP_PARKING_LOTS ORDER BY ID";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ParkingLot lot = new ParkingLot();
                lot.setId(rs.getInt("ID"));
                lot.setName(rs.getString("NAME"));
                lot.setAddress(rs.getString("ADDRESS"));
                lot.setCapacity(rs.getInt("CAPACITY"));
                lots.add(lot);
            }
        }
        return lots;
    }
}
