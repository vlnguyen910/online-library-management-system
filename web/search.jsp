<%-- 
    Document   : search
    Created on : Jun 24, 2025, 10:18:40 PM
    Author     : ADMIN
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Search Result</title>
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
                    <a href="MainController?action=ViewNewBook&field=${param.field}&keyword=${param.keyword}">Back to Home</a> |
                    <a href="ViewProfile.jsp">Change Profile</a> |
                    <a href="wishlist.jsp">View Wishlist</a> |
                    <a href="MainController?action=Logout">Logout</a>
                    <form action="MainController" method="get" style="margin-top: 10px;">
                        <label for="field">Search by:</label>
                        <select name="field" required>
                            <option value="title" <c:if test="${param.field == 'title'}">selected</c:if>>Title</option>
                            <option value="author" <c:if test="${param.field == 'author'}">selected</c:if>>Author</option>
                            <option value="category" <c:if test="${param.field == 'category'}">selected</c:if>>Category</option>
                            </select>

                            <input type="text" name="keyword" placeholder="Search..." required value="${param.keyword}" />

                        <input type="submit" name="action" value="Search" />
                    </form>

                </c:when>
                <c:otherwise>
                    <a href="login.jsp">Login</a> |
                    <a href="sign_up.jsp">Sign Up</a>
                    <form action="MainController" method="get" style="margin-top: 10px;">
                        <label for="field">Search by:</label>
                        <select name="field" required>
                            <option value="title" <c:if test="${param.field == 'title'}">selected</c:if>>Title</option>
                            <option value="author" <c:if test="${param.field == 'author'}">selected</c:if>>Author</option>
                            <option value="category" <c:if test="${param.field == 'category'}">selected</c:if>>Category</option>
                            </select>

                            <input type="text" name="keyword" placeholder="Search..." required value="${param.keyword}" />

                        <input type="submit" name="action" value="Search" />
                    </form>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- Message -->
        <c:if test="${not empty NOFI}">
            <p style="color: green;">${NOFI}</p>
        </c:if>

        <!-- Content -->
        <h3>Search Results:</h3>

        <c:choose>
            <c:when test="${not empty BOOK_LIST}">
                <c:forEach var="book" items="${BOOK_LIST}">
                    <div class="book-card">
                        <a href="MainController?action=ViewBookDetail&id=${book.id}">
                            <img src="${book.url}" alt="${book.title}" />
                            <h4>${book.title}</h4>
                        </a>

                        <c:choose>
                            <c:when test="${book.available_copies > 0 && not empty sessionScope.USER}">
                                <form action="MainController" method="post" style="margin-top: 5px;">
                                    <input type="hidden" name="action" value="RequestBorrow" />
                                    <input type="hidden" name="txtid" value="${book.id}" />
                                    <input type="hidden" name="keyword" value="${param.keyword}" />
                                    <input type="hidden" name="field" value="${param.field}" />
                                    <input type="hidden"  name="action" value="Request Borrow">
                                    <input type="submit" value="Add To Wishlist" />
                                </form>

                            </c:when>
                            <c:when test="${empty sessionScope.USER}">
                                <p><a href="login.jsp">Login to borrow</a></p>
                            </c:when>
                        </c:choose>
                    </div>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <h3>Your finding items do not exist</h3>
            </c:otherwise>
        </c:choose>
    </body>
</html>
