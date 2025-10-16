package com.smartparking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.smartparking.models.Issue;
import com.smartparking.util.DBConnectionUtil;

public class IssueService {

    // Report a new issue
    public boolean reportIssue(Issue issue) throws Exception {
        String sql = "INSERT INTO SP_ISSUES (ID, USER_ID, TITLE, DESCRIPTION, STATUS) " +
                     "VALUES (SP_ISSUE_SEQ.NEXTVAL, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, issue.getUserId());
            ps.setString(2, issue.getTitle());
            ps.setString(3, issue.getDescription());
            ps.setString(4, "Pending"); // default status
            return ps.executeUpdate() > 0;
        }
    }

    // Get all issues for admin
    public List<Issue> getAllIssues() throws Exception {
        List<Issue> issues = new ArrayList<>();
        String sql = "SELECT i.ID, i.USER_ID, i.TITLE, i.DESCRIPTION, i.STATUS, u.NAME AS USERNAME " +
                     "FROM SP_ISSUES i " +
                     "JOIN SP_USERS u ON i.USER_ID = u.USER_ID " +
                     "ORDER BY i.ID DESC";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Issue issue = new Issue();
                issue.setId(rs.getInt("ID"));
                issue.setUserId(rs.getInt("USER_ID"));
                issue.setTitle(rs.getString("TITLE"));
                issue.setDescription(rs.getString("DESCRIPTION"));
                issue.setStatus(rs.getString("STATUS"));
                issue.setUserName(rs.getString("USERNAME"));
                issues.add(issue);
            }
        }
        return issues;
    }

    // Update issue status (admin action)
    public void updateIssueStatus(int issueId, String status) throws Exception {
        String sql = "UPDATE SP_ISSUES SET STATUS=? WHERE ID=?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, issueId);
            ps.executeUpdate();
        }
    }
}
