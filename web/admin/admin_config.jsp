
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- 
    Document   : admin_config_update
    Created on : Jun 10, 2025, 1:08:38 AM
    Author     : nguye
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Admin Page</title>
    </head>
    <body>
        <h1>Config</h1>
        <c:if test="${sessionScope.USER eq null or sessionScope.USER>role ne 'admin'}">
            <c:redirect url="home.jsp"/>
        </c:if>

        <div class="message">
            <c:if test="${requestScope.MSG ne null}">
                ${requestScope.MSG}
            </c:if>
        </div>

        <p><a href="${pageContext.request.contextPath}/MainController?action=showUpdateConfig">Edit</a></p>
        <p><a href="${pageContext.request.contextPath}/admin/admin.jsp"">Back</a></p>

        <table>
            <thead>
                <tr>
                    <th>Key</th>
                    <th>Value</th>
                    <th>Description</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="sc" items="${requestScope.CONFIG_LIST}">
                    <tr>
                        <th>${sc.key}</th>
                        <th>${sc.value}</th>
                        <th>${sc.desc}</th>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </body>
</html>
