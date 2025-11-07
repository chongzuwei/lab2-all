package com.example.healthhub.controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if(session == null || session.getAttribute("username") == null) {
            // not logged in -> redirect to login
            resp.sendRedirect("loginPage.jsp");
            return;
        }
        req.getRequestDispatcher("profile.jsp").forward(req, resp);
    }
}
