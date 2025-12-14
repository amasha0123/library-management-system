package controller;

import model.Reservation;
import dao.ReservationDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/reserve")
public class ReservationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String studentName = request.getParameter("studentName");
            String bookIdStr = request.getParameter("bookId");

            if (bookIdStr == null || bookIdStr.trim().isEmpty()) {
                throw new IllegalArgumentException("Book ID is missing!");
            }

            int bookId = Integer.parseInt(bookIdStr);

            Reservation r = new Reservation();
            r.setStudentName(studentName);
            r.setBookId(bookId);

            ReservationDAO dao = new ReservationDAO();
            dao.reserveBook(r);

            HttpSession session = request.getSession();
            session.setAttribute("message", "Book reserved successfully!");
            response.sendRedirect("reserveForm.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Reservation failed: " + e.getMessage());
            request.getRequestDispatcher("reserveForm.jsp").forward(request, response);
        }
    }
}
