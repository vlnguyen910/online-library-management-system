<%-- 
    Document   : admin_update_inventory
    Created on : Jun 29, 2025, 9:17:55 PM
    Author     : nguye
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Admin</title>
    </head>
    <body>
        <h2>Update Inventory</h2>
        <a href="${pageContext.request.contextPath}/MainController?action=getBookList">Back</a>

        <p>
            <c:if test="${requestScope.MSG ne null}">
                ${requestScope.MSG}
            </c:if>
        </p>

        <form action="${pageContext.request.contextPath}/MainController" method="post">
            <input type="hidden" name="bookId" value="${param.id}">
            <label for="update_copies">Update Quantity</label>
            <input type="number" name="update_copies" min="1">
            <label for="description">Description</label>
            <select name="description">
                <option value="add">Add</option>
                <option value="remove">Remove</option>
            </select>
            <button type="submit" name="action" value="updateInventory">Save</button>
        </form>
    </body>
</html>
