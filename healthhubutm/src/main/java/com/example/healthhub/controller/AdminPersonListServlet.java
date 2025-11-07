package com.example.healthhub.controller;

import com.example.healthhub.model.Person;
import com.example.healthhub.repo.PersonRepo;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/person/list")
public class AdminPersonListServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {
 req.setAttribute("persons", PersonRepo.getAll());
 req.getRequestDispatcher("/WEB-INF/admin/Admin_person_list.jsp").forward(req, resp);
 }
}