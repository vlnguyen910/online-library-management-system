<%-- 
    Document   : cart
    Created on : Jun 24, 2025, 9:58:52 PM
    Author     : ADMIN
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Borrow Cart</title>
    </head>
    <jsp:include page="header.jsp" />
    <body>
        <c:choose>
            <c:when test="${not empty sessionScope.CART}">
                <table border="1">
                    <tr>
                        <th>ID</th>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Action</th>
                    </tr>
                    <c:forEach var="b" items="${sessionScope.CART}">
                        <tr>
                            <td>${b.id}</td>
                            <td>${b.title}</td>
                            <td>${b.author}</td>
                            <td><a href="MainController?action=RemoveFromCart&id=${b.id}">Remove</a></td>
                    </tr>
                </c:forEach>
            </table>

            <form action="MainController" method="post">
                <button type="submit" name="action" value="SendBorrowRequest">Submit Request</button> 
            </form>
        </c:when>
        <c:otherwise>
            <p>Your cart is empty.</p>
        </c:otherwise>
    </c:choose>
</body>
</html>
