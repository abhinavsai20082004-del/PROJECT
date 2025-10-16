package com.smartparking.schema;

import java.sql.Connection;
import java.sql.SQLException;

import com.smartparking.models.Booking;
import com.smartparking.models.Issue;
import com.smartparking.models.ParkingLot;
import com.smartparking.models.ParkingSlot;
import com.smartparking.models.User;
import com.smartparking.util.DBConnectionUtil;

public class SchemaInitializer {

    public static void main(String[] args) {
        try (Connection conn = DBConnectionUtil.getConnection()) {
            System.out.println("✅ Oracle JDBC Driver loaded successfully.");
            System.out.println("🔗 Connected to Oracle database as user: " + conn.getMetaData().getUserName());

            // 1. Create all tables (add Issue)
            SchemaGenerator.createTables(conn,
                User.class,
                ParkingLot.class,
                ParkingSlot.class,
                Booking.class,
                Issue.class  // Added Issue table
            );

            // 2. Create sequences (add Issue sequence)
            SchemaGenerator.createBookingSequence(conn);
            SchemaGenerator.createParkingLotSequence(conn);
            SchemaGenerator.createParkingSlotSequence(conn);
            SchemaGenerator.createIssueSequence(conn);
            SchemaGenerator.createUserSequence(conn);


            // 3. Insert default admin
            SchemaGenerator.insertDefaultAdmin(conn);

            System.out.println("✅ Schema initialization completed successfully.");

        } catch (SQLException e) {
            System.err.println("❌ Error initializing schema: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("❌ Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
