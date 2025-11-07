package com.example.healthhub.controller;

import com.example.healthhub.model.Person;
import com.example.healthhub.repo.PersonRepo;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/bmi")
public class BmiServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        int yob = Integer.parseInt(req.getParameter("yob"));
        double height = 0;
        double weight = 0;
try {
   height = Double.parseDouble(req.getParameter("height"));
   weight = Double.parseDouble(req.getParameter("weight"));
 if (height <= 0 || weight <= 0) throw new IllegalArgumentException();
} catch (Exception e) {
 req.setAttribute("errorMessage", "Height and weight must be positive numbers!");
 req.getRequestDispatcher("/form.jsp").forward(req, resp);
 return;
}
        
        String gender = req.getParameter("gender");
        String[] interests = req.getParameterValues("interest");

        Person p = new Person(name, yob, height, weight, gender, interests);
        
        // Save person to repository
        PersonRepo.add(p);
        
        req.setAttribute("name", p.getName());
        req.setAttribute("a", p.getAge());
        req.setAttribute("g", p.getGender());
        req.setAttribute("bmi", String.format("%.2f", p.getBmi()));
        req.setAttribute("c", p.getCategory());
        req.setAttribute("interests", p.getInterests());

        req.getRequestDispatcher("result.jsp").forward(req, resp);
    }
}