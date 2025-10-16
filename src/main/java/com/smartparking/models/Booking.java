package com.smartparking.models;

import java.sql.Timestamp;

import com.smartparking.annotations.Column;
import com.smartparking.annotations.Table;

@Table(name = "SP_BOOKINGS")
public class Booking {

    @Column(name = "ID", type = "NUMBER", primaryKey = true, nullable = false)
    private int id;

    @Column(name = "USER_ID", type = "NUMBER", foreignKey = "SP_USERS(USER_ID)", nullable = false)
    private int userId;

    @Column(name = "SLOT_ID", type = "NUMBER", foreignKey = "SP_PARKING_SLOT(ID)", nullable = false)
    private int slotId;

    @Column(name = "FROM_TIME", type = "TIMESTAMP", nullable = false)
    private Timestamp fromTime;

    @Column(name = "TO_TIME", type = "TIMESTAMP", nullable = false)
    private Timestamp toTime;

    // Additional fields for JSP or display
    private String lotName;
    private String slotCode;
    private String status;
    private String userName; // optional for admin view

    // ===== Constructors =====
    public Booking() {}

    public Booking(int userId, int slotId, Timestamp fromTime, Timestamp toTime) {
        this.userId = userId;
        this.slotId = slotId;
        this.fromTime = fromTime;
        this.toTime = toTime;
    }

    // ===== Getters & Setters =====
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getSlotId() { return slotId; }
    public void setSlotId(int slotId) { this.slotId = slotId; }

    public Timestamp getFromTime() { return fromTime; }
    public void setFromTime(Timestamp fromTime) { this.fromTime = fromTime; }

    public Timestamp getToTime() { return toTime; }
    public void setToTime(Timestamp toTime) { this.toTime = toTime; }

    public String getLotName() { return lotName; }
    public void setLotName(String lotName) { this.lotName = lotName; }

    public String getSlotCode() { return slotCode; }
    public void setSlotCode(String slotCode) { this.slotCode = slotCode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    // ===== Debugging =====
    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", userId=" + userId +
                ", slotId=" + slotId +
                ", fromTime=" + fromTime +
                ", toTime=" + toTime +
                ", lotName='" + lotName + '\'' +
                ", slotCode='" + slotCode + '\'' +
                ", status='" + status + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }
}
