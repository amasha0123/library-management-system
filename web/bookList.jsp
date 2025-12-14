<%-- 
    Document   : bookList
    Created on : Apr 25, 2025, 9:37:35 AM
    Author     : gmaha
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<body>
    <h2>Book List</h2>
    <c:forEach var="book" items="${bookList}">
        <p>${book.title} by ${book.author} - ${book.status}
        <c:if test="${book.status == 'Available'}">
            <a href="reserveForm.jsp?bookId=${book.id}">Reserve</a>
        </c:if>
        </p>
    </c:forEach>
</body>
</html>
