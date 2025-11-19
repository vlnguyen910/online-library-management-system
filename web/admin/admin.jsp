
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 
    Document   : admin
    Created on : Jun 9, 2025, 11:34:57 PM
    Author     : nguye
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Admin Dashboard</title>
    </head>
    <body>
        <!--Admin Auth-->
        <c:if test="${sessionScope.USER eq null or sessionScope.USER.role ne 'admin'}">
            <c:redirect url="home.jsp"/>
        </c:if>
        
        <p><a href="${pageContext.request.contextPath}/MainController?action=getStat">Dashboard</a></p>
        <p><a href="${pageContext.request.contextPath}/MainController?action=getUserList">Member</a></p>
        <p><a href="${pageContext.request.contextPath}/MainController?action=getBookList">Book</a></p>
        <p><a href="${pageContext.request.contextPath}/MainController?action=getConfigList">Config</a></p>
        <p><a href="${pageContext.request.contextPath}/MainController?action=viewRequest">Request</a></p>
        <p><a href="${pageContext.request.contextPath}/MainController?action=Logout">Log Out</a></p>
    </body>
</html>
