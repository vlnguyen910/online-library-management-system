<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Book Detail</title>
        <style>
            .header {
                border-bottom: 1px solid #ccc;
                padding: 10px;
                margin-bottom: 20px;
            }
            .book-detail {
                border: 1px solid #ccc;
                padding: 20px;
                width: 400px;
                margin: auto;
            }
        </style>
    </head>
    <body>
        <!-- Header Section -->
        <div class="header">
            <c:choose>
                <c:when test="${not empty sessionScope.USER}">
                    <h4>Welcome ${sessionScope.USER.name}</h4>
                    <a href="MainController?action=ViewNewBook&user=true">Back to Home</a> |
                    <a href="MainController?action=View_Profile">Change Profile</a> |
                    <a href="MainController?action=Logout">Logout</a> 
                </c:when>
                <c:otherwise>   
                    <a href="login.jsp">Login</a> |
                    <a href="sign_up.jsp">Sign Up</a> |
                    <a href="MainController?action=ViewNewBook">Back to Home</a>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- Content Section -->
        <c:choose>
            <c:when test="${not empty BOOK_DETAIL}">
                <div class="book-detail">
                    <c:choose>
                        <c:when test="${sessionScope.USER.role eq 'admin'}">
                            <form action="MainController" method="post" enctype="multipart/form-data">
                                <div>
                                    <a href="MainController?action=getBookList">Back</a>
                                    <a href="admin_update_inventory.jsp?id=${BOOK_DETAIL.id}"">Update Quantity</a>
                                </div>

                                <input type="hidden" name="bookId" value="${BOOK_DETAIL.id}">
                                <input type="hidden" name="url" value="${BOOK_DETAIL.url}">
                                <input type="hidden" name="action" value="updateBookInfo">
                                <img src="${BOOK_DETAIL.url}" width="200" height="300" alt="Book Image"><br><br>

                                <div class="file-upload">
                                    <label for="cover">+ Upload Cover</label>
                                    <input type="file" name="cover" id="cover" accept="image/*" onchange="previewImage(event)">
                                    <img id="preview" src="#" alt="Image Preview" style="max-width: 200px; display:none; margin-top:10px;">
                                </div>

                                <h2>
                                    <input type="text" name="title" value="${BOOK_DETAIL.title}" required>
                                </h2>
                                <p><strong>Author:</strong><input type="text" name="author" value="${BOOK_DETAIL.author}" required></p>
                                <p><strong>Published Year:</strong><input type="number" name="year" value="${BOOK_DETAIL.published_year}" required></p>
                                <p><strong>Category:</strong>
                                    <select name="category" required>
                                        <option value="Programming">Programming</option>
                                        <option value="Software Engineering">Software Engineering</option>
                                        <option value="Architecture">Architecture</option>
                                        <option value="Beginner">Beginner</option>
                                    </select>
                                </p>
                                <c:if test="${param.mode eq 'update'}">
                                    <input type="submit" value="Save">
                                </c:if>
                            </form>
                        </c:when>

                        <c:otherwise>
                            <img src="${BOOK_DETAIL.url}" width="200" height="300" alt="Book Image"><br><br>
                            <h2>${BOOK_DETAIL.title}</h2>
                            <p><strong>Author:</strong> ${BOOK_DETAIL.author}</p>
                            <p><strong>Published Year:</strong> ${BOOK_DETAIL.published_year}</p>
                            <p><strong>Category:</strong> ${BOOK_DETAIL.category}</p>
                            <p><strong>Available Copies:</strong> ${BOOK_DETAIL.available_copies}</p>

                            <c:choose>
                                <c:when test="${BOOK_DETAIL.available_copies > 0 and not empty sessionScope.USER}">
                                    <form action="MainController" method="post">
                                        <input type="hidden" name="bookId" value="${BOOK_DETAIL.id}">
                                        <input type="hidden" name="action" value="RequestBorrowFromBookDetail">
                                        <input type="hidden" value="Request Borrow">
                                        <input type="submit" value="Add to wishlist">
                                    </form>
                                </c:when>
                                <c:when test="${empty sessionScope.USER}">
                                    <p><a href='login.jsp'>Login to borrow this book</a></p>
                                </c:when>
                                <c:otherwise>
                                    <p style="color:red;">This book is currently unavailable.</p>
                                </c:otherwise>
                            </c:choose>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:when>
            <c:otherwise>
                <h3>Book not found.</h3>
            </c:otherwise>
        </c:choose>

        <script>
            function previewImage(event) {
                const input = event.target;
                const preview = document.getElementById('preview');

                if (input.files && input.files[0]) {
                    const reader = new FileReader();

                    reader.onload = function (e) {
                        preview.src = e.target.result;
                        preview.style.display = 'block';
                    }

                    reader.readAsDataURL(input.files[0]);
                }
            }
        </script>
    </body>
</html>