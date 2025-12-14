package controller;

import dao.UserDAO;
import model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login") // URL pattern for this servlet
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Set request encoding to handle special characters
        req.setCharacterEncoding("UTF-8");

        // Get username and password from the login form
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Validate user credentials using DAO
        UserDAO dao = new UserDAO();
        User user = dao.validateUser(username, password);

        if (user != null) {
            // Create a session and store user info
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            // Redirect to dashboard after successful login
            resp.sendRedirect("dashboard.jsp");
        } else {
            // Redirect to error page if login fails
            resp.sendRedirect("error.jsp");
        }
    }

    // Optional: Handle GET requests (redirect to login page)
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect("login.jsp");
    }
}
