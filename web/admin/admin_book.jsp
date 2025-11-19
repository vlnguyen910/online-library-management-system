<%-- 
    Document   : admin_book
    Created on : Jun 20, 2025, 11:54:11 PM
    Author     : nguye
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Book</title>
    </head>
    <body>
        <c:if test="${sessionScope.USER eq null or sessionScope.USER.role ne 'admin'}">
            <c:redirect url="home.jsp"/>
        </c:if>

        <h1>Book Management</h1>
        <a href="${pageContext.request.contextPath}/admin/admin.jsp"">Back</a>

        <!--search book by field-->
        <form action="${pageContext.request.contextPath}/MainController" method="get">
            <label for="field">Search by:</label>
            <select name="field" required>
                <option value="title">Title</option>
                <option value="author">Author</option>
                <option value="category">Category</option>
            </select>
            <input type="text" name="keyword" placeholder="Search..." required>
            <input type="submit" name="action" value="Search">
        </form>

        
        <p>
            <c:if test="${requestScope.MSG ne null}">
                ${requestScope.MSG}
            </c:if>
        </p>

        <!--display book list-->
        <a href="admin_add_book.jsp">Add New</a>
        <a href="${pageContext.request.contextPath}/MainController?action=getInventoryRecord">View Inventory Record</a>
        
        <table>
            <thead>
                <tr>
                    <th>Cover</th>
                    <th>Title</th>
                    <th>Author</th>
                    <th>ISBN</th>
                    <th>Category</th>
                    <th>Publish Year</th>
                    <th>Total Copies</th>
                    <th>Available Copies</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="b" items="${requestScope.BOOK_LIST}">
                    <tr>
                        <td><img src="${b.url}" alt="notfound.png" height="100" width="100"/></td>
                        <td>${b.title}</td>
                        <td>${b.author}</td>
                        <td>${b.isbn}</td>
                        <td>${b.category}</td>
                        <td>${b.published_year}</td>
                        <td>${b.total_copies}</td>
                        <td>${b.available_copies}</td>
                        <td>${b.status}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/MainController?action=chageBookStatus&id=${b.id}">Change Status</a>
                            <a href="${pageContext.request.contextPath}/MainController?action=ViewBookDetail&id=${b.id}&mode=update">Edit</a>
                            <a href="${pageContext.request.contextPath}/admin/admin_update_inventory.jsp?id=${b.id}">Update Copies</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </body>
</html>
