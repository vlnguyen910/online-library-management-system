<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <head>
        <title>New Book</title>
    </head>

    <body>
        <div class="form-container">
            <h2>Add New Book</h2>
            <div>
                <a href="${pageContext.request.contextPath}/MainController?action=getBookList">Back</a>
            </div>

            <form action="${pageContext.request.contextPath}/MainController" method="post" enctype="multipart/form-data">
                <div class="file-upload">
                    <label for="cover">+ Upload Cover</label>
                    <input type="file" name="cover" id="cover" accept="image/*" onchange="previewImage(event)">
                    <img id="preview" src="#" alt="Image Preview" style="max-width: 200px; display:none; margin-top:10px;">
                </div>
                
                <label for="title">Title</label>
                <input type="text" name="title" id="title" required>

                <label for="author">Author</label>
                <input type="text" name="author" id="author" required>

                <label for="isbn">ISBN</label>
                <input type="number" name="isbn" id="isbn" required>

                <label for="category">Category</label>
                <select name="category" required="">
                    <option value="Programming">Programming</option>    
                    <option value="Software Engineering">Software Engineering</option>
                    <option value="Architecture">Architecture</option>
                    <option value="Beginner">Beginner</option>
                </select>

                <label for="published_year">Published Year</label>
                <input type="number" name="published_year" id="published_year" min="1000" max="2100">

                <label for="total_copies">Total Copies</label>
                <input type="number" name="total_copies" id="total_copies" min="1">

                <div class="form-buttons">
                    <button type="submit" name="action" value="addBook" class="add-btn">Add Book</button>
                    <button type="reset" class="clear-btn">Clear</button>
                </div>
            </form>
        </div>

        <!--preview upload file-->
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
