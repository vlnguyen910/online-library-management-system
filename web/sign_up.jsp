<%-- 
    Document   : sign_up
    Created on : Jul 12, 2025, 2:24:10 PM
    Author     : HP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Sign up | <a href="MainController?action=home">Home</a></h1>
        <form action="MainController" method="post">
            <label for="name">Name</label>
            <input type="text" name="name" required="" value="${param.name}"/><br>
            <label for="email">Email</label>
            <input type="email" name="email" required="" value="${param.email}"/><br>
            <label for="password">Password</label>
            <input type="password" name="password" required="" value="${param.password}"/><br>
            <label for="confirm">Confirm Password</label>
            <input type="password" name="confirm" required="" value="${param.confirm}"/><br>
            <input type="submit" name="action" value="Sign_Up">
        </form>
        <p>Already have an account? <a href="MainController?action=LoginPage">Login!</a></p>
        <div class="message">
            <c:if test="${requestScope.MSG ne null}">
                <p style="color: red">${requestScope.MSG}</p>
            </c:if>
        </div>
    </body>
</html>
