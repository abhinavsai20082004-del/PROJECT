package com.smartparking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.smartparking.models.User;
import com.smartparking.util.DBConnectionUtil;

public class UserService {

    public boolean registerUser(User user) throws Exception {
        String sql = "INSERT INTO SP_USERS (USER_ID, NAME, EMAIL, PASSWORD, ROLE) " +
                     "VALUES (SP_USER_SEQ.NEXTVAL, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, "user");
            return ps.executeUpdate() > 0;
        }
    }

    public User login(String email, String password) throws Exception {
        String sql = "SELECT * FROM SP_USERS WHERE EMAIL=? AND PASSWORD=?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("USER_ID"));
                    u.setName(rs.getString("NAME"));
                    u.setEmail(rs.getString("EMAIL"));
                    u.setRole(rs.getString("ROLE"));
                    return u;
                }
            }
        }
        return null;
    }

    public List<User> getAllUsers() throws Exception {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM SP_USERS";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("USER_ID"));
                u.setName(rs.getString("NAME"));
                u.setEmail(rs.getString("EMAIL"));
                u.setRole(rs.getString("ROLE"));
                users.add(u);
            }
        }
        return users;
    }
}
