<%-- 
    Document   : borrow_history
    Created on : Jun 21, 2025, 1:15:55 PM
    Author     : ADMIN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Borrow History</title>
        <style>
            table {
                border-collapse: collapse;
                width: 80%;
                margin: 20px auto;
            }
            th, td {
                border: 1px solid #ccc;
                padding: 8px;
                text-align: center;
            }
            th {
                background-color: #f2f2f2;
            }
            .header {
                border-bottom: 1px solid #ccc;
                padding: 10px;
                margin-bottom: 20px;
            }
        </style>
    </head>
    <div class="header">
        <c:choose>
            <c:when test="${not empty sessionScope.USER}">
                <h4>Welcome ${sessionScope.USER.name}</h4>
                <a href="MainController?action=ViewNewBook">Back to Home</a> |
                <a href="MainController?action=ViewHistory">Borrow History</a> |
                <a href="LogoutController">Logout</a> | 
                <a href="ViewProfile.jsp">Change Profile</a>
            </c:when>
            <c:otherwise>
                <a href="login.jsp">Login</a> | 
                <a href="sign_up.jsp">Sign Up</a> | 
                <a href="MainController?action=ViewNewBook">Back to Home</a>
            </c:otherwise>
        </c:choose>
    </div>

    <h2 style="text-align:center;">Borrow Request History</h2>
    <c:choose>
        <c:when test="${not empty REQUEST_HISTORY}">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Book Title</th>
                        <th>Request Date</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="req" items="${REQUEST_HISTORY}" varStatus="loop">
                    <tr>
                        <td>${loop.count}</td>
                        <td>${req.book.title}</td>
                        <td>${req.requestDate}</td>
                        <td>${req.status}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p style="text-align:center; color:red;">No borrow requests found.</p>
        </c:otherwise>
    </c:choose>

    <h2 style="text-align:center;">Borrow Records</h2>
    <c:choose>
        <c:when test="${not empty BORROW_HISTORY}">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Book Title</th>
                        <th>Borrow Date</th>
                        <th>Due Date</th>
                        <th>Return Date</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="record" items="${BORROW_HISTORY}" varStatus="loop">
                    <tr>
                        <td>${loop.count}</td>
                        <td>${record.book.title}</td>
                        <td>${record.borrowDate}</td>
                        <td>${record.dueDate}</td>
                        <td>
                    <c:choose>
                        <c:when test="${not empty record.returnDate}">
                            ${record.returnDate}
                        </c:when>
                        <c:otherwise>
                            Not returned
                        </c:otherwise>
                    </c:choose>
                    </td>
                    <td>${record.status}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p style="text-align:center; color:red;">No borrow records found.</p>
        </c:otherwise>
    </c:choose>

</body>
</html>
