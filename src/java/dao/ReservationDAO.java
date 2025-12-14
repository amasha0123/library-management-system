package dao;

import model.Reservation;
import java.sql.*;
import java.util.*;

public class ReservationDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/userlogin";
    private static final String USER = "root";
    private static final String PASSWORD = "GMAgma2002#";

    // Reserve a book
    public void reserveBook(Reservation r) {
        String sqlInsert = "INSERT INTO reservations (book_id, student_name, reservation_date) VALUES (?, ?, NOW())";
        String sqlUpdateBook = "UPDATE books SET status='Reserved' WHERE id=?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement psInsert = conn.prepareStatement(sqlInsert);
             PreparedStatement psUpdateBook = conn.prepareStatement(sqlUpdateBook)) {

            psInsert.setInt(1, r.getBookId());
            psInsert.setString(2, r.getStudentName());
            psInsert.executeUpdate();

            psUpdateBook.setInt(1, r.getBookId());
            psUpdateBook.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get all reservations with book titles
    public List<Reservation> getAllReservations() {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT r.id, r.student_name, r.reservation_date, b.title AS book_title, r.book_id " +
                     "FROM reservations r JOIN books b ON r.book_id = b.id";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setId(rs.getInt("id"));
                r.setStudentName(rs.getString("student_name"));
                r.setReservationDate(rs.getString("reservation_date"));
                r.setBookId(rs.getInt("book_id"));
                r.setBookTitle(rs.getString("book_title"));
                list.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
