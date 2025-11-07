package com.example.healthhub.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if(username == null || password == null) {
            req.setAttribute("errorMessage", "Invalid login!");
            req.getRequestDispatcher("loginPage.jsp").forward(req, resp);
            return;
        }

        boolean valid =
            (username.equals("admin") && password.equals("admin123")) ||
            (username.equals("user1") && password.equals("user123")) ||
            (username.equals("john") && password.equals("john123"));

        if(valid) {
            HttpSession session = req.getSession();
            session.setAttribute("username", username);
            String role = username.equals("admin") ? "admin" : "user";
            session.setAttribute("userrole", role);

            req.setAttribute("welcomeMessage", "Welcome back, " + username + "!");
            // Forward to dashboard (attributes kept in request)
            req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
        } else {
            req.setAttribute("errorMessage", "Invalid login!");
            req.getRequestDispatcher("errorPage.jsp").forward(req, resp);
        }
    }
}
