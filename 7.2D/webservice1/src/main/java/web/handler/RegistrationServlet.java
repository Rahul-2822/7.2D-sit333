package web.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import web.service.RegistrationService;

public class RegistrationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<head><title>Registration Page</title></head>");
        out.println("<body>");
        out.println("<h2>User Registration</h2>");

        out.println("<form method='post' action='/reg'>");

        out.println("Username: <input type='text' id='username' name='username'><br><br>");
        out.println("Password: <input type='password' id='password' name='password'><br><br>");
        out.println("Confirm Password: <input type='password' id='confirmPassword' name='confirmPassword'><br><br>");
        out.println("First Name: <input type='text' id='fname' name='fname'><br><br>");
        out.println("Last Name: <input type='text' id='lname' name='lname'><br><br>");
        out.println("Email: <input type='text' id='email' name='email'><br><br>");
        out.println("Date of Birth: <input type='text' id='dob' name='dob' placeholder='yyyy-mm-dd'><br><br>");

        out.println("<input type='submit' id='registerButton' value='Register'>");
        out.println("</form>");

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");
        String fName = req.getParameter("fname");
        String lName = req.getParameter("lname");
        String email = req.getParameter("email");
        String dob = req.getParameter("dob");

        String result = RegistrationService.register(
                username, password, confirmPassword, fName, lName, email, dob);

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<head><title>Registration Result</title></head>");
        out.println("<body>");
        out.println("<h2 id='result'>" + result + "</h2>");
        out.println("<a href='/reg'>Back to Registration</a>");
        out.println("</body>");
        out.println("</html>");
    }
}