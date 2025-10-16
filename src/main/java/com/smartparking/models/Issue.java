package com.smartparking.models;

import com.smartparking.annotations.Column;
import com.smartparking.annotations.Table;

@Table(name="SP_ISSUES")
public class Issue {
    @Column(name="ID", type="NUMBER", primaryKey=true, nullable=false)
    private int id;

    @Column(name="USER_ID", type="NUMBER", foreignKey="SP_USERS(USER_ID)", nullable=false)
    private int userId;

    @Column(name="TITLE", type="VARCHAR2(100)", nullable=false)
    private String title;

    @Column(name="DESCRIPTION", type="VARCHAR2(400)", nullable=false)
    private String description;

    @Column(name="STATUS", type="VARCHAR2(20)", nullable=false)
    private String status;

    private String userName; // for JSP display

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
}
