package com.example.healthhub.controller;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.*;

@WebServlet("/admin")
public class AdminController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Map<String,String>> users = new ArrayList<>();
        users.add(Map.of("username","admin","role","admin"));
        users.add(Map.of("username","user1","role","user"));
        users.add(Map.of("username","john","role","user"));

        req.setAttribute("userList", users);
        req.getRequestDispatcher("adminPage.jsp").forward(req, resp);
    }
}
