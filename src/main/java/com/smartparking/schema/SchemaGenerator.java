package com.smartparking.schema;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.smartparking.annotations.Column;
import com.smartparking.annotations.Table;

public class SchemaGenerator {

    public static void createTable(Connection conn, Class<?> clazz) throws SQLException {
        if (!clazz.isAnnotationPresent(Table.class)) return;

        Table table = clazz.getAnnotation(Table.class);
        StringBuilder sb = new StringBuilder("CREATE TABLE " + table.name() + " (");

        Field[] fields = clazz.getDeclaredFields();
        String pk = null;

        for (Field f : fields) {
            if (!f.isAnnotationPresent(Column.class)) continue;

            Column col = f.getAnnotation(Column.class);
            sb.append(col.name()).append(" ").append(col.type());

            if (!col.nullable()) sb.append(" NOT NULL");
            sb.append(", ");

            if (col.primaryKey()) pk = col.name();
        }

        if (pk != null) sb.append("PRIMARY KEY (").append(pk).append("), ");
        sb.setLength(sb.length() - 2); // Remove last comma and space
        sb.append(")");

        System.out.println("\n🧩 Generated DDL: " + sb + "\n");

        try (Statement st = conn.createStatement()) {
            st.execute(sb.toString());
            System.out.println("✅ Table created: " + table.name());
        } catch (SQLException e) {
            System.out.println("⚠️  Skipping creation of " + table.name() + " (may already exist): " + e.getMessage());
        }
    }

    public static void createTables(Connection conn, Class<?>... classes) throws SQLException {
        for (Class<?> clazz : classes) {
            createTable(conn, clazz);
        }
    }

    public static void createBookingSequence(Connection conn) {
        createSequenceIfNotExists(conn, "SP_BOOKING_SEQ");
    }

    public static void createParkingLotSequence(Connection conn) {
        createSequenceIfNotExists(conn, "SP_PARKING_LOT_SEQ");
    }

    public static void createParkingSlotSequence(Connection conn) {
        createSequenceIfNotExists(conn, "SP_PARKING_SLOT_SEQ");
    }

    public static void createIssueSequence(Connection conn) {
        createSequenceIfNotExists(conn, "SP_ISSUE_SEQ");
    }

    public static void createUserSequence(Connection conn) {
        createSequenceIfNotExists(conn, "SP_USER_SEQ");
    }

    private static void createSequenceIfNotExists(Connection conn, String sequenceName) {
        String checkSql = "SELECT COUNT(*) FROM ALL_SEQUENCES WHERE SEQUENCE_NAME = ?";
        String createSql = "CREATE SEQUENCE " + sequenceName + " START WITH 1 INCREMENT BY 1 NOCACHE NOCYCLE";

        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, sequenceName.toUpperCase());

            try (ResultSet rs = checkStmt.executeQuery()) {
                if (rs.next() && rs.getInt(1) == 0) {
                    try (Statement createStmt = conn.createStatement()) {
                        createStmt.execute(createSql);
                        System.out.println("✅ Sequence created: " + sequenceName);
                    }
                } else {
                    System.out.println("ℹ️  Sequence already exists: " + sequenceName);
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error creating sequence " + sequenceName + ": " + e.getMessage());
        }
    }

    public static void insertDefaultAdmin(Connection conn) {
        String checkSql = "SELECT COUNT(*) FROM SP_USERS WHERE ROLE = 'admin'";
        String insertSql = "INSERT INTO SP_USERS (USER_ID, NAME, EMAIL, PASSWORD, ROLE) " +
                           "VALUES (SP_USER_SEQ.NEXTVAL, ?, ?, ?, ?)";

        try (
            PreparedStatement checkPs = conn.prepareStatement(checkSql);
            PreparedStatement insertPs = conn.prepareStatement(insertSql)
        ) {
            try (ResultSet rs = checkPs.executeQuery()) {
                if (rs.next() && rs.getInt(1) == 0) {
                    insertPs.setString(1, "Abhinav");                           // name
                    insertPs.setString(2, "abhinavsai@gmail.com");             // email
                    insertPs.setString(3, "Abhinav2004");                      // password
                    insertPs.setString(4, "admin");                            // role
                    insertPs.executeUpdate();

                    System.out.println("✅ Default admin user created: Abhinav");
                } else {
                    System.out.println("ℹ️  Admin user already exists.");
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Failed to insert admin user: " + e.getMessage());
        }
    }
}
