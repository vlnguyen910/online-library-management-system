<%-- 
    Document   : editProfile
    Created on : Jun 19, 2025, 6:22:23 PM
    Author     : HP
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
        <c:if test = "${empty sessionScope.USER}">
            <c:redirect url="home.jsp"/>
        </c:if>
        <form action="MainController" method="post">
            <p>Name <input type="text" name="name" value="${sessionScope.USER.name}"/></p>
            <p>Email <input type="email" name="email" value="${sessionScope.USER.email}" readonly=""/></p>
            <p>Password <input type="text" name="password" value="${sessionScope.USER.password}"/></p>
            <input type="submit" name="action" value="Update_Profile"/>
        </form>
            <a href="viewProfile.jsp">Cancel</a>
    </body>
</html>
