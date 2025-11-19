<%-- 
    Document   : admin_dashboard
    Created on : Jul 9, 2025, 8:26:40 PM
    Author     : nguye
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Dash Board</h1>
        <a href="${pageContext.request.contextPath}/admin/admin.jsp">Back</a>
        <c:if test="${sessionScope.USER eq null or sessionScope.USER.role ne 'admin'}">
            <c:redirect url="home.jsp"/>
        </c:if>

        <h2>Statistics</h2>
        <ul>
            <li>Total Books: ${requestScope.totalBooks}</li>
            <li>Total Users: ${requestScope.totalUsers}</li>
            <li>Currently Borrowed Books: ${requestScope.borrowedBooks}</li>
            <li>Average Borrow Duration: ${requestScope.avgBorrowDuration} days</li>
        </ul>

        <h2>Monthly Borrowing Statistics</h2>
        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
        <canvas id="borrowChart" width="600" height="300"></canvas>
        <script>
            const ctx = document.getElementById('borrowChart').getContext('2d');
            const chart = new Chart(ctx, {
            type: 'bar',
                    data: {
                    labels: [
            <c:forEach var="entry" items="${monthlyStats}" varStatus="status">
                    "${entry.key}"<c:if test="${!status.last}">,</c:if>
            </c:forEach>
                    ],
                            datasets: [{
                            label: 'Borrow Count',
                                    data: [
            <c:forEach var="entry" items="${monthlyStats}" varStatus="status">
                ${entry.value}<c:if test="${!status.last}">,</c:if>
            </c:forEach>
                                    ],
                                    backgroundColor: 'rgba(54, 162, 235, 0.6)',
                                    borderColor: 'rgba(54, 162, 235, 1)',
                                    borderWidth: 1
                            }]
                    },
                    options: {
                    scales: {
                    y: {
                    beginAtZero: true,
                            title: {display: true, text: 'Number of Borrows'}
                    },
                            x: {
                            title: {display: true, text: 'Month'}
                            }
                    }
                    }
            });
        </script>

        <h2>Top 5 Most Borrowed Books</h2>
        <table border="1" cellpadding="5" cellspacing="0">
            <tr>
                <th>Number</th>
                <th>Cover</th>
                <th>Title</th>
                <th>Author</th>
            </tr>
            <c:forEach var="book" items="${topBooks}" varStatus="status">
                <tr>
                    <td>${status.index + 1}</td>
                    <td><img src="${book.url}" alt="assets/notfound.png" width="100" height="100"/></td>
                    <td>${book.title}</td>
                    <td>${book.author}</td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
