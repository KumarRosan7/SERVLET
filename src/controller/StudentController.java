package controller;

import DAO.StudentDAO;
import entity.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/student")
public class StudentController extends HttpServlet {
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(
                request.getParameter("id")
        );
        String name =
                request.getParameter("name");
        String domain =
                request.getParameter("domain");
        Student student =
                new Student(id, name, domain);

        StudentDAO dao =
                new StudentDAO();

        boolean saved =
                dao.saveStudent(student);

        if (saved) {

            response.sendRedirect("success.html");

        } else {

            response.setContentType("text/html");

            response.getWriter().println(
                    "<h2>Student data could not be saved.</h2>"
            );
        }
    }
}