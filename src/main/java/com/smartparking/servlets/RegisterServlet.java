package com.smartparking.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.smartparking.dao.UserService;
import com.smartparking.models.User;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User u = new User();
            u.setName(name);
            u.setEmail(email);
            u.setPassword(password);

            UserService us = new UserService();
            boolean success = us.registerUser(u);

            if (success) {
                // Redirect to login.jsp with a success message as a query parameter
                resp.sendRedirect("login.jsp?success=Successfully+registered.+Please+login.");
            } else {
                req.setAttribute("message", "Registration failed");
                req.getRequestDispatcher("register.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
