<%-- 
    Document   : admin_user
    Created on : Jul 9, 2025, 2:43:51 PM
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
        <c:if test="${sessionScope.USER eq null or sessionScope.USER.role ne 'admin'}">
            <c:redirect url="home.jsp"/>
        </c:if>

        <h1>Members Management</h1>
        <a href="${pageContext.request.contextPath}/admin/admin.jsp"">Back</a>

        <c:if test="${not empty requestScope.MSG}">
            <p>${requestScope.MSG}</p>
        </c:if>

        <form action="MainController" method="get">
            <input type="text" name="txtsearch" placeholder="Enter email to search" value="${requestScope.txtsearch}">
            <button type="submit" name="action" value="searchUser">Search</button>
        </form> 

        <c:choose>
            <c:when test="${not empty requestScope.USER_LIST}">
                <table>
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Status</th>
                            <th>Action</th>  
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="u" items="${requestScope.USER_LIST}">
                            <tr>
                                <td>${u.name}</td>
                                <td>${u.email}</td>
                                <td>${u.status}</td>
                                <td>
                                    <form action="${pageContext.request.contextPath}/MainController" method="post" style="display:inline;">
                                        <input type="hidden" name="id" value="${u.id}">
                                        <input type="hidden" name="txtsearch" value="${requestScope.txtsearch}">
                                        <c:if test="${u.role ne 'admin'}">
                                            <button type="submit" name="action" value="changeUserStatus">Change Status</button>
                                        </c:if>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>User not exist!</p>
            </c:otherwise>
        </c:choose>
    </body>
</html>
