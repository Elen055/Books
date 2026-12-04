<%@ page import="myPackage.BooksDAO" %>
<%@ page import="myPackage.Books" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <%
        BooksDAO dao = new BooksDAO();
        List<Books> list = dao.getAllBooks();

        for (int i = 0; i < list.size(); i++) {
            Books book = list.get(i);
    %>

    <p style="color:hotpink; text-alin:center"><%= book.toString() %></p>
    <%
        }
    %>
</head>

</html>
