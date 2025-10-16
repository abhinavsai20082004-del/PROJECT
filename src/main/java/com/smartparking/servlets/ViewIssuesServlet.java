package com.smartparking.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.IssueService;
import com.smartparking.models.Issue;

@WebServlet("/ViewIssuesServlet")
public class ViewIssuesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            IssueService is = new IssueService();
            List<Issue> issues = is.getAllIssues();
            req.setAttribute("issues", issues);
            req.getRequestDispatcher("viewissues.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error loading issues", e);
        }
    }
}
