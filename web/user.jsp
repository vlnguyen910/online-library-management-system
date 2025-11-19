<%-- 
    Document   : user
    Created on : Jun 21, 2025, 7:51:32 PM
    Author     : ADMIN
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>User Home Page</title>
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
        <!-- Header -->
        <div class="header">
            <c:choose>
                <c:when test="${not empty sessionScope.USER}">
                    <h4>Welcome ${sessionScope.USER.name}</h4>
                    <a href="MainController?action=View_Profile">Change Profile</a> |
                    <a href="MainController?action=ViewHistory">Borrow History</a> |
                    <a href="wishlist.jsp">View Wishlist</a> |
                    <a href="MainController?action=Logout">Logout</a>
                </c:when>
                <c:otherwise>
                    <a href="login.jsp">Login</a> |
                    <a href="sign_up.jsp">Sign Up</a> |
                    <a href="MainController?action=ViewNewBook&user=true">Back to Home</a>
                </c:otherwise>
            </c:choose>

            <form action="MainController" method="get" style="margin-top: 10px;">
                <label for="field">Search by:</label>
                <select name="field" required>
                    <option value="title" ${param.field == 'title' ? 'selected' : ''}>Title</option>
                    <option value="author" ${param.field == 'author' ? 'selected' : ''}>Author</option>
                    <option value="category" ${param.field == 'category' ? 'selected' : ''}>Category</option>
                </select>
                <input type="text" name="keyword" placeholder="Search..." required value="${param.keyword}">
                <input type="submit" name="action" value="Search">
            </form>
        </div>

        <!-- Notification -->
        <c:if test="${not empty NOFI}">
            <p style="color:green;">${NOFI}</p>
        </c:if>

        <!-- Content -->
        <div class="content">
            <h2>New Books</h2>
            <form action="MainController" method="get" style="margin-top: 10px;">
                <label for="category">Filter by Category:</label>
                <select name="category">
                    <option value="">All</option>
                    <option value="Programming">Programming</option>
                    <option value="Software Engineering">Software Engineering</option>
                    <option value="Beginner">Beginner</option>
                    <option value="Architecture">Architecture</option>
                    <option value="Abailable">Available</option>
                </select>
                <input type="hidden"  name="action" value="FilterCategory">
                <input type="submit"  value="Filter">
            </form>

            <c:choose>
                <c:when test="${not empty NEW_BOOKS}">
                    <c:forEach var="book" items="${NEW_BOOKS}">
                        <div class="book-card">
                            <a href="MainController?action=ViewBookDetail&id=${book.id}">
                                <img src="${book.url}" alt="${book.title}" /><br/>
                                <h4>${book.title}</h4>
                            </a>

                            <c:choose>
                                <c:when test="${book.available_copies > 0}">
                                    <form action="BorrowController" method="post" style="margin-top: 5px;">
                                        <input type="hidden" name="action" value="RequestBorrow" />
                                        <input type="hidden" name="txtid" value="${book.id}" />
<!--                                        <input type="submit" value="Add to Wishlist" />-->
                                    </form>
                                </c:when>
                                <c:otherwise>
                                    <p style="color:red;">Out of Stock</p>
                                </c:otherwise>
                            </c:choose>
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
