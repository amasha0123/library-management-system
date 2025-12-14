<%-- 
    Document   : searchBook
    Created on : Apr 25, 2025, 9:36:57 AM
    Author     : gmaha
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
<body>
    <h2>Search Books</h2>
    <form action="book" method="get">
        <input type="text" name="keyword" placeholder="Enter title or author" required />
        <input type="submit" value="Search" />
    </form>
</body>
</html>
