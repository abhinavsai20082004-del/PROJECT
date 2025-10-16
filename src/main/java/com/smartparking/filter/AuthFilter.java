package com.smartparking.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/*") // Intercept all requests
public class AuthFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
                
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String uri = req.getRequestURI();
        boolean isLoginPage = uri.endsWith("index.jsp") || uri.endsWith("LoginServlet") || uri.contains("css") || uri.contains("js") || uri.contains("RegisterServlet") || uri.contains("register.jsp");

        boolean loggedIn = (session != null && session.getAttribute("user") != null);

        if (!loggedIn && !isLoginPage) {
            req.setAttribute("message", "Please login first.");
            req.getRequestDispatcher("index.jsp").forward(request, response);
        } else {
            chain.doFilter(request, response);
        }
    }

    public void init(FilterConfig config) {}
    public void destroy() {}
}
