<%-- 
    Document   : header
    Created on : Jun 24, 2025, 10:24:24 PM
    Author     : ADMIN
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="header" style="border-bottom: 1px solid #ccc; padding: 10px; margin-bottom: 20px;">
    <c:choose>
        <c:when test="${not empty sessionScope.USER}">
            <h4>Welcome, ${sessionScope.USER.name}</h4>
            <a href="MainController?action=ViewNewBook">Back to home</a> |
            <a href="MainController?action=Logout">Logout</a> |
            <a href="ViewProfile.jsp">Change Profile</a> |
            <a href="MainController?action=ViewHistory">View History</a> |
            <a href="wishlist.jsp">View Wishlist</a>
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
            <option value="title">Title</option>
            <option value="author">Author</option>
            <option value="category">Category</option>
        </select>
        <input type="text" name="keyword" placeholder="Search..." required>
        <input type="submit" name="action" value="Search">
    </form>
</div>
