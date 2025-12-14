<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="dao.BookDAO, model.Book, java.util.List" %>
<%@ page session="true" %>

<html>
<head><title>Reserve Book</title></head>
<body>
    <h2>Reserve a Book</h2>

    <%
        String message = (String) session.getAttribute("message");
        if (message != null) {
    %>
        <p style="color:green;"><%= message %></p>
    <%
        session.removeAttribute("message");
        }
    %>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <p style="color:red;"><%= error %></p>
    <%
        }
    %>

    <form action="reserve" method="post">
        Your Name: <input type="text" name="studentName" required /><br/>
        Book: 
        <select name="bookId" required>
            <%
                BookDAO bookDao = new BookDAO();
                List<Book> books = bookDao.getAvailableBooks();
                for (Book b : books) {
            %>
                <option value="<%= b.getId() %>"><%= b.getTitle() %> by <%= b.getAuthor() %></option>
            <%
                }
            %>
        </select><br/>
        <input type="submit" value="Reserve Book" />
    </form>

    <br/>
    <a href="viewReservations.jsp">View All Reservations</a>
</body>
</html>
