
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 
    Document   : login
    Created on : Jun 9, 2025, 3:54:17 PM
    Author     : nguye
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
    </head>
    <body>
        <!--login form-->
        <div class="">
            <div class="form-container">
                <p><h1>Login | <a href="MainController?action=home">Home</a></h1></p>
                <form action="MainController" method="post">
                    <label for="email">Email</label>
                    <input type="email" name="email" required="" value="${param.email}">
                    <label for="password">Password</label>
                    <input type="password" name="password" required="" value="${param.password}">
                    <input type="submit" name="action" value="Login">
                </form>
                <p>Don't have an account? <a href="MainController?action=Sign_UpPage">Register!</a></p>
            </div>
            <!--display message-->    
            <div class="message">
                <c:if test="${requestScope.MSG ne null}">
                    <p style="color: red">${requestScope.MSG}</p>
                </c:if>
            </div>
        </div>
    </body>
</html>
