package com.school.servlet;

import com.school.dao.StudentDAO;
import com.school.model.Student;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
@WebServlet("/register")
public class RegisterStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("RegisterStudentServlet doPost() CALLED");


        Student s = new Student(
                request.getParameter("firstName"),
                request.getParameter("lastName"),
                request.getParameter("email"),
                request.getParameter("phone"),
                request.getParameter("dob"),
                request.getParameter("gender"),
                request.getParameter("course")
        );


        StudentDAO dao = new StudentDAO();
        dao.addStudent(s);

        response.sendRedirect("view");
    }
}
