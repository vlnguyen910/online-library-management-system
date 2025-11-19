<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="dto.Book" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Home Page</title>
        <style>
            .book-card {
                border: 1px solid #ccc;
                border-radius: 10px;
                padding: 10px;
                margin: 10px;
                width: 150px;
                text-align: center;
                float: left;
                transition: transform 0.2s;
            }
            .book-card:hover {
                transform: scale(1.05);
            }
            .book-card img {
                width: 120px;
                height: 160px;
                object-fit: cover;
                margin-bottom: 10px;
            }
            .header {
                border-bottom: 1px solid #ccc;
                padding: 10px;
                margin-bottom: 20px;
            }
        </style>
    </head>
    <body>
        <div class="header">
            <p>
                <a href="login.jsp">Login</a> |              
                <a href="sign_up.jsp">Sign up</a>
            </p>

            <form action="MainController" method="get">
                <label for="field">Search by:</label>
                <select name="field" required>
                    <option value="title">Title</option>
                    <option value="author">Author</option>
                    <option value="category">Category</option>
                </select>
                <input type="text" name="keyword" placeholder="Search..." required>
                <input type="submit" name="action" value="Search">
            </form>

        </div>

        <c:if test="${not empty NOFI}">
            <p style="color:red;">${NOFI}</p>
        </c:if>

        <div class="content">
            <h2>New Books</h2>
            <form action="MainController" method="get" style="margin: 10px;">
                <label for="category">Filter by Category:</label>
                <select name="category">
                    <option value="">All</option>
                    <option value="Programming">Programming</option>
                    <option value="Software Engineering">Software Engineering</option>
                    <option value="Beginner">Beginner</option>
                    <option value="Architecture">Architecture</option>
                    <option value="Abailable">Available</option>
                </select>
                <input type="submit" name="action" value="FilterCategory">
            </form>
            <c:choose>
                <c:when test="${not empty NEW_BOOKS}">
                    <c:forEach var="book" items="${NEW_BOOKS}">
                        <div class="book-card">
                            <a href="MainController?action=ViewBookDetail&id=${book.id}">
                                <img src="${book.url}" alt="${book.title}" /><br/>
                                <h4>${book.title}</h4>
                            </a>
                        </div>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <p>No new books found.</p>
                </c:otherwise>
            </c:choose>
        </div>
    </body>
</html>
