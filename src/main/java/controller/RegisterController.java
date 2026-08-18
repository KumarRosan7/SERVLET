package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.StudentService;

import java.io.IOException;

@WebServlet("/register")
public class RegisterController extends HttpServlet {
    private StudentService studentService = new StudentService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        long redgno = Long.parseLong(request.getParameter("redgno"));
        String password = request.getParameter("password");

        boolean isRegistered = studentService.register(id, name, email, redgno, password);

        if (isRegistered) {
            response.sendRedirect("login.html?msg=registered");
        } else {
            response.sendRedirect("register.html?error=failed");
        }
    }
}