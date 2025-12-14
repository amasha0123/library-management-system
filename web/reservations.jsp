<%-- 
    Document   : reservations
    Created on : Dec 14, 2025, 3:09:23 PM
    Author     : gmaha
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Reservations!</h1>
        <h2>Reserved Books</h2>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Book Title</th>
        <th>Student Name</th>
        <th>Reservation Date</th>
    </tr>
<%
    ReservationDAO dao = new ReservationDAO();
    List<Reservation> reservations = dao.getAllReservations();
    for (Reservation r : reservations) {
%>
    <tr>
        <td><%= r.getId() %></td>
        <td><%= r.getBookTitle() %></td>
        <td><%= r.getStudentName() %></td>
        <td><%= r.getReservationDate() %></td>
    </tr>
<% } %>
</table>

    </body>
</html>
