package com.smartparking.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.IssueService;
import com.smartparking.models.Issue;

@WebServlet("/ReportIssueServlet")
public class ReportIssueServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String userIdStr = req.getParameter("userId");
            if(userIdStr == null || userIdStr.isEmpty()) {
                throw new ServletException("User ID is missing. Please login again.");
            }

            int userId = Integer.parseInt(userIdStr);
            String title = req.getParameter("title");
            String description = req.getParameter("description");

            Issue issue = new Issue();
            issue.setUserId(userId);
            issue.setTitle(title);
            issue.setDescription(description);

            IssueService is = new IssueService();
            boolean reported = is.reportIssue(issue);

            if(reported) {
                req.setAttribute("success", "✅ Issue reported successfully!");
                req.getRequestDispatcher("reportissue.jsp").forward(req, resp);
            } else {
                req.setAttribute("error", "❌ Failed to report the issue. Try again.");
                req.getRequestDispatcher("reportissue.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            throw new ServletException("Error reporting issue", e);
        }
    }
}
