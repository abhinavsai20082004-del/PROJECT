package com.smartparking.models;

import com.smartparking.annotations.Column;
import com.smartparking.annotations.Table;

@Table(name="SP_PARKING_LOTS")
public class ParkingLot {

    @Column(name="ID", type="NUMBER", primaryKey=true, nullable=false)
    private int id;

    @Column(name="NAME", type="VARCHAR2(50)", nullable=false)
    private String name;

    @Column(name="ADDRESS", type="VARCHAR2(100)", nullable=false)
    private String address;

    @Column(name="CAPACITY", type="NUMBER", nullable=false)
    private int capacity;

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
}
