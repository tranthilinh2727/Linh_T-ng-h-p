<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Thêm sản phẩm</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body {
            background-color: #f0f4f8;
            font-family: 'Segoe UI', Tahoma, sans-serif;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 600px;
            margin: 60px auto;
            background-color: #ffffff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 6px 16px rgba(0,0,0,0.1);
        }

        h3 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
        }

        .form-group {
            margin-bottom: 18px;
        }

        label {
            display: block;
            margin-bottom: 6px;
            font-weight: 600;
            color: #555;
        }

        input[type="text"],
        input[type="number"],
        input[type="file"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 6px;
            box-sizing: border-box;
            transition: border-color 0.3s;
        }

        input:focus {
            border-color: #66afe9;
            outline: none;
        }

        .form-check {
            display: flex;
            align-items: center;
            margin-bottom: 18px;
        }

        .form-check-input {
            margin-right: 8px;
        }

        .error {
            color: #d9534f;
            font-size: 0.9em;
            margin-top: 4px;
        }

        .btn-primary,
        .btn-secondary {
            padding: 10px 18px;
            border: none;
            border-radius: 6px;
            font-weight: bold;
            cursor: pointer;
            transition: background-color 0.3s;
            text-decoration: none;
            display: inline-block;
        }

        .btn-primary {
            background-color: #007bff;
            color: white;
        }

        .btn-primary:hover {
            background-color: #0056b3;
        }

        .btn-secondary {
            background-color: #6c757d;
            color: white;
        }

        .btn-secondary:hover {
            background-color: #5a6268;
        }

        .btn-group {
            display: flex;
            justify-content: space-between;
            margin-top: 20px;
        }

        .alert {
            padding: 10px;
            background-color: #f8d7da;
            color: #721c24;
            border-radius: 6px;
            margin-bottom: 20px;
        }

        .preview-img {
            margin-top: 10px;
            max-width: 120px;
            border-radius: 6px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>

<div class="container">
    <h3>🛒 Thêm sản phẩm mới</h3>

    <c:if test="${not empty error}">
        <div class="alert">
                ${error}
        </div>
    </c:if>

    <form:form method="post"
               modelAttribute="product"
               action="${pageContext.request.contextPath}/products/add"
               enctype="multipart/form-data">

        <div class="form-group">
            <form:label path="name">Tên sản phẩm</form:label>
            <form:input path="name"/>
            <form:errors path="name" cssClass="error"/>
        </div>

        <div class="form-group">
            <form:label path="price">Giá</form:label>
            <form:input path="price" type="number" step="0.01"/>
            <form:errors path="price" cssClass="error"/>
        </div>

        <div class="form-group">
            <form:label path="stock">Số lượng</form:label>
            <form:input path="stock" type="number"/>
            <form:errors path="stock" cssClass="error"/>
        </div>

        <div class="form-check">
            <form:checkbox path="status" cssClass="form-check-input" id="statusCheck"/>
            <label for="statusCheck">Còn bán</label>
        </div>

        <div class="form-group">
            <label for="file">Ảnh sản phẩm</label>
            <input type="file" name="file" id="file" onchange="previewImage(event)"/>
            <img id="preview" class="preview-img" style="display:none;" />
        </div>

        <div class="btn-group">
            <button type="submit" class="btn-primary">Thêm mới</button>
            <a href="${pageContext.request.contextPath}/products" class="btn-secondary">Quay lại</a>
        </div>
    </form:form>
</div>

<script>
    function previewImage(event) {
        const input = event.target;
        const preview = document.getElementById('preview');
        if (input.files && input.files[0]) {
            const reader = new FileReader();
            reader.onload = function(e) {
                preview.src = e.target.result;
                preview.style.display = 'block';
            };
            reader.readAsDataURL(input.files[0]);
        }
    }
</script>

</body>
</html>
