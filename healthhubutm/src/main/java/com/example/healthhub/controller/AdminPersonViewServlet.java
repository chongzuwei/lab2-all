package com.example.healthhub.controller;

import com.example.healthhub.model.Person;
import com.example.healthhub.repo.PersonRepo;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/person/view")
public class AdminPersonViewServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {
 String id = req.getParameter("id");
 int index = Integer.parseInt(id);
 Person p = PersonRepo.findByIndex(index);
 req.setAttribute("person", p);
 req.setAttribute("index", index);
 req.getRequestDispatcher("/WEB-INF/admin/Admin_person_view.jsp").forward(req, resp);
 }
}