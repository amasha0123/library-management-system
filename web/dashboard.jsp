<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return; // prevent further execution
    }
%>
<h2>Welcome, <%= user.getUsername() %> [<%= user.getRole() %>]</h2>

<% if ("Student".equals(user.getRole())) { %>
    <a href="searchBook.jsp">Search & Reserve Books</a><br/>
<% } else if ("Admin".equals(user.getRole())) { %>
    <a href="addBook.jsp">Add Books</a><br/>
    <a href="viewReservations.jsp">View Reservations</a><br/>
<% } %>

<a href="logout">Logout</a>
