<%-- 
    Document   : inventory_record
    Created on : Jul 9, 2025, 8:04:41 AM
    Author     : nguye
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Inventory Record</h1>

        <c:if test="${requestScope.MSG ne null}">
            <p>${requestScope.MSG}</p>
        </c:if>
        <a href="${pageContext.request.contextPath}/MainController?action=getBookList"">Back</a>
        <c:choose>
            <c:when test="${requestScope.LIST ne null and not empty requestScope.LIST}">
                <table>
                    <thead>
                        <tr>
                            <th>Book</th>
                            <th>Create Date</th>
                            <th>Update Copies</th>
                            <th>Description</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="i" items="${requestScope.LIST}">
                            <tr>
                                <td>
                                    <c:choose>
                                        <c:when test="${i.book ne null and i.book.id ne null}">
                                            <a href="MainController?action=ViewBookDetail&id=${i.book.id}">
                                                ${i.book.title}
                                            </a>
                                        </c:when>
                                        <c:otherwise>
                                            No book information
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>${i.createDate}</td>
                                <td>${i.updateQuantity}</td>
                                <td>${i.desc}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>Record is empty!</p>
            </c:otherwise>
        </c:choose>
    </body>
</html>
