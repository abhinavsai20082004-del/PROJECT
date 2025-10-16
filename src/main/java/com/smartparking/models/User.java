package com.smartparking.models;

import com.smartparking.annotations.Column;
import com.smartparking.annotations.Table;

@Table(name="SP_USERS")
public class User {
    @Column(name="USER_ID", type="NUMBER", primaryKey=true, nullable=false)
    private int id;

    @Column(name="NAME", type="VARCHAR2(50)", nullable=false)
    private String name;

    @Column(name="EMAIL", type="VARCHAR2(50)", nullable=false)
    private String email;

    @Column(name="PASSWORD", type="VARCHAR2(50)", nullable=false)
    private String password;

    @Column(name="ROLE", type="VARCHAR2(10)", nullable=false)
    private String role;

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
