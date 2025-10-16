package com.smartparking.models;

import com.smartparking.annotations.Column;
import com.smartparking.annotations.Table;

@Table(name="SP_PARKING_SLOT")
public class ParkingSlot {

    @Column(name="ID", type="NUMBER", primaryKey=true, nullable=false)
    private int id;

    @Column(name="LOT_ID", type="NUMBER", foreignKey="SP_PARKING_LOTS(ID)", nullable=false)
    private int lotId;

    @Column(name="SLOT_CODE", type="VARCHAR2(10)", nullable=false)
    private String slotCode;

    @Column(name="TYPE", type="VARCHAR2(20)", nullable=false)
    private String type;

    @Column(name="STATUS", type="VARCHAR2(20)", nullable=false)
    private String status;

    // Additional field for JSP display
    private String lotName;

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getLotId() { return lotId; }
    public void setLotId(int lotId) { this.lotId = lotId; }

    public String getSlotCode() { return slotCode; }
    public void setSlotCode(String slotCode) { this.slotCode = slotCode; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLotName() { return lotName; }
    public void setLotName(String lotName) { this.lotName = lotName; }
}
