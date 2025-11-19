<%-- 
    Document   : ViewProfile
    Created on : Jun 19, 2025, 6:57:50 PM
    Author     : HP
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <style>
            .edit-form {
                display: none;
                margin-left: 100px;
            }
        </style>
    </head>
    <body>
        
        <c:if test = "${empty sessionScope.USER}">
            <c:redirect url="home.jsp"/>
        </c:if>
        <h2>Your Profile</h2>
        <%--<c:if test = "${not empty MSG}">--%>
            <p style="color: green">${MSG}</p>
        <%--</c:if>--%>

        <div>
            <span><strong>Name:</strong> ${sessionScope.USER.name}</span>
            <button onclick="disPlayForm('name')">Edit</button>

            <form class="edit-form" id="name" action="MainController" method="post">
                <input type="text" name="name" value="${sessionScope.USER.name}" required=""/> <br>
                <input type="hidden" name="password" value="${sessionScope.USER.password}"/>
                <input type="submit" name="action" value="Update_Profile"/>
            </form>
        </div>
        <div>
            <span><strong>Email:</strong> ${sessionScope.USER.email}</span>
        </div>
        <div>
            <span><strong>Password:</strong> **********</span>
            <button onclick="disPlayForm('password')">Edit</button>

            <form class="edit-form" id="password" action="MainController" method="post">
                <input type="password" name="password" placeholder="New Password" required=""/><br>
                <input type="password" name="confirmPassword" placeholder="Confirm Password" required=""/><br>
                <input type="hidden" name="name" value="${sessionScope.USER.name}"/>
                <input type="submit" name="action" value="Update_Profile"/>
            </form>
        </div>
                <br>
                <form action="MainController" method="post">
                    <button type="submit" name="action" value="ViewNewBook">Home</button>
                </form>
        <script>
            function disPlayForm(formId) {
                const form = document.getElementById(formId);
                form.style.display = (form.style.display === 'block') ? 'none' : 'block';
            }
        </script>
    </body>
</html>
