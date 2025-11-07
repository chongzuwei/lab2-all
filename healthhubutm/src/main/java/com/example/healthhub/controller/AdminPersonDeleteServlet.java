package com.example.healthhub.controller;

import com.example.healthhub.model.Person;
import com.example.healthhub.repo.PersonRepo;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;


@WebServlet("/admin/person/delete")
public class AdminPersonDeleteServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req, HttpServletResponse resp)
 throws ServletException, IOException {
 int index = Integer.parseInt(req.getParameter("id"));
 PersonRepo.deleteByIndex(index);
 resp.sendRedirect(req.getContextPath() + "/admin/person/list");
 }
}