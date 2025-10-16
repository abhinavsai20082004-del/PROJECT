package com.smartparking.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.IssueService;

@WebServlet("/UpdateIssueServlet")
public class UpdateIssueServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int issueId = Integer.parseInt(req.getParameter("issueId"));
        String status = req.getParameter("status");

        try {
            IssueService is = new IssueService();
            is.updateIssueStatus(issueId, status);

            resp.sendRedirect("ViewIssuesServlet");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
