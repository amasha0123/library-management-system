<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="dao.ReservationDAO, model.Reservation, java.util.List" %>
<%@ page session="true" %>

<html>
<head>
    <title>All Reservations</title>
</head>
<body>
    <h2>All Reservations</h2>

    <%
        ReservationDAO dao = new ReservationDAO();
        List<Reservation> reservations = dao.getAllReservations();
        if (reservations.isEmpty()) {
    %>
        <p>No reservations found.</p>
    <%
        } else {
    %>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Book</th>
                <th>Student</th>
                <th>Reservation Date</th>
            </tr>
            <%
                for (Reservation r : reservations) {
            %>
            <tr>
                <td><%= r.getId() %></td>
                <td><%= r.getBookTitle() %></td>
                <td><%= r.getStudentName() %></td>
                <td><%= r.getReservationDate() %></td>
            </tr>
            <%
                }
            %>
        </table>
    <%
        }
    %>

    <br/>
    <a href="reserveForm.jsp">Reserve Another Book</a>
</body>
</html>
