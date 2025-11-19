<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
    <head>
        <title>All Book Requests</title>
            <style>
        table { border-collapse: collapse; width: 80%; margin: 20px auto; }
        th, td { border: 1px solid #333; padding: 8px; text-align: left; }
        th { background: #eee; }
        .btn-container { text-align: center; margin-top: 20px; }
        .SaveButton{
            width: 90%;
            text-align: right;
        }
    </style>
    </head>
    <body>
        <c:if test="${empty sessionScope.USER}">
            <c:redirect url="login.jsp"></c:redirect>
        </c:if>

        <h2 style="text-align:center;">All Book Requests</h2>

        <c:if test="${not empty REQUEST}">
            <form action="MainController" method="post">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>User Name</th>
                            <th>User Email</th>
                            <th>Book Title</th>
                            <th>Request Date</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="req" items="${REQUEST}">
                            <tr>
                                <td>${req.id}</td>
                                <td>${req.user.name}</td>
                                <td>${req.user.email}</td>
                                <td>${req.book.title}</td>
                                <td>${req.requestDate}</td>
                                <td>

                                    <input type="hidden" name="id" value="${req.id}">
                                    <select name="status_${req.id}">
                                        <option value="pending" ${req.status == 'pending' ? 'selected' : ''}>Pending</option>
                                        <option value="approved" ${req.status == 'approved' ? 'selected' : ''}>Approved</option>
                                        <option value="rejected" ${req.status == 'rejected' ? 'selected' : ''}>Rejected</option>
                                    </select>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div class="SaveButton">
                <input type="submit" name="action" value="updateStatus">
                </div>
                <a href="${pageContext.request.contextPath}/admin/admin.jsp"">Back</a>
            </form>
        </c:if>

        <c:if test="${empty REQUEST}">
            <p style="text-align:center;">No requests found!</p>
        </c:if>

        <c:if test="${not empty MSG}">
            <p style="text-align:center; color:red;">${MSG}</p>
        </c:if>

    </body>
</html>
