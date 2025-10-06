<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Đăng ký tài khoản</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <style>
        body {
            background-color: #f0f4f8;
            font-family: 'Segoe UI', Tahoma, sans-serif;
        }

        .container {
            max-width: 450px;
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
        input[type="password"],
        input[type="email"],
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

        .error {
            color: #d9534f;
            font-size: 0.9em;
            margin-top: 4px;
        }

        .btn-submit {
            width: 100%;
            padding: 10px;
            background-color: #28a745;
            border: none;
            color: white;
            font-weight: bold;
            border-radius: 6px;
            cursor: pointer;
            transition: background-color 0.3s;
        }

        .btn-submit:hover {
            background-color: #218838;
        }

        .login-link {
            text-align: center;
            margin-top: 20px;
            font-size: 0.95em;
        }

        .login-link a {
            color: #007bff;
            text-decoration: none;
        }

        .login-link a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<div class="container">
    <h3>Đăng ký tài khoản</h3>

    <form:form method="post"
               modelAttribute="userRegisterDTO"
               action="${pageContext.request.contextPath}/register"
               enctype="multipart/form-data">

        <div class="form-group">
            <form:label path="username">Tên đăng nhập</form:label>
            <form:input path="username"/>
            <form:errors path="username" cssClass="error"/>
        </div>

        <div class="form-group">
            <form:label path="password">Mật khẩu</form:label>
            <form:password path="password"/>
            <form:errors path="password" cssClass="error"/>
        </div>

        <div class="form-group">
            <form:label path="email">Email</form:label>
            <form:input path="email"/>
            <form:errors path="email" cssClass="error"/>
        </div>

        <div class="form-group">
            <form:label path="avatar">Ảnh đại diện</form:label>
            <form:input path="avatar" type="file"/>
            <form:errors path="avatar" cssClass="error"/>
        </div>

        <button type="submit" class="btn-submit">Đăng ký</button>
    </form:form>

    <div class="login-link">
        Bạn đã có tài khoản?
        <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
    </div>
</div>

</body>
</html>
