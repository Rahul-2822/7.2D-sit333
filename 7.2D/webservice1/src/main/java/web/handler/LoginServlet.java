package web.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.LoginService;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String username = req.getParameter("username");
        String password = req.getParameter("passwd");
        String dob = req.getParameter("dob");

        String loginStatus = "fail";
        String message;

        if (LoginService.login(username, password, dob)) {
            loginStatus = "success";
            message = "Welcome " + username + "!";
        } else {
            message = "Invalid credentials. Please try again.";
        }

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();

        writer.println("<!DOCTYPE html>");
        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>" + loginStatus + "</title>");
        writer.println("<meta charset='UTF-8'>");
        writer.println("</head>");
        writer.println("<body>");
        writer.println("<h1 id='login-status'>Login status: " + loginStatus + "</h1>");
        writer.println("<p id='login-message'>" + message + "</p>");
        writer.println("<a href='../pages/login.html'>Back to Login</a>");
        writer.println("</body>");
        writer.println("</html>");
    }
}