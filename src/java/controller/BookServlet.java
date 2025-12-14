package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import dao.BookDAO;
import model.Book;
import java.io.IOException;

@WebServlet("/book") // This is the URL pattern for this servlet
public class BookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Set request encoding to handle special characters
        request.setCharacterEncoding("UTF-8");

        // Get parameters from the form
        String title = request.getParameter("title");
        String author = request.getParameter("author");

        // Create a Book object and set its properties
        Book b = new Book();
        b.setTitle(title);
        b.setAuthor(author);
        b.setStatus("Available");

        // Save the book using DAO
        BookDAO dao = new BookDAO();
        dao.addBook(b);

        // Redirect to dashboard after successful insertion
        response.sendRedirect("dashboard.jsp");
    }

    // Optional: Handle GET requests if needed
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // For now, just forward GET to POST
        doPost(request, response);
    }
}
