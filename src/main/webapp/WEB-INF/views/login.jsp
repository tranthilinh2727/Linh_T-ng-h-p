<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
  <title>Đăng nhập</title>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <style>
    body {
      background-color: #f2f2f2;
      font-family: 'Segoe UI', Tahoma, sans-serif;
    }

    .container {
      max-width: 400px;
      margin: 60px auto;
      background-color: #fff;
      padding: 30px;
      border-radius: 8px;
      box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    }

    h3 {
      text-align: center;
      margin-bottom: 25px;
      color: #333;
    }

    .form-group {
      margin-bottom: 15px;
    }

    label {
      display: block;
      margin-bottom: 6px;
      font-weight: bold;
      color: #555;
    }

    input[type="text"],
    input[type="password"] {
      width: 100%;
      padding: 10px;
      border: 1px solid #ccc;
      border-radius: 5px;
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
      border-radius: 5px;
      cursor: pointer;
      transition: background-color 0.3s;
    }

    .btn-submit:hover {
      background-color: #0056b3;
    }

    .alert {
      margin-top: 15px;
      padding: 10px;
      background-color: #f8d7da;
      color: #721c24;
      border-radius: 5px;
    }

    .register-link {
      text-align: center;
      margin-top: 20px;
      font-size: 0.95em;
    }

    .register-link a {
      color: #007bff;
      text-decoration: none;
    }

    .register-link a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>

<div class="container">
  <h3>Đăng nhập</h3>

  <form:form method="post"
             modelAttribute="userLoginDTO"
             action="${pageContext.request.contextPath}/login">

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

    <button type="submit" class="btn-submit">Đăng nhập</button>
  </form:form>

  <c:if test="${not empty error}">
    <div class="alert">
        ${error}
    </div>
  </c:if>

  <div class="register-link">
    Bạn chưa có tài khoản?
    <a href="${pageContext.request.contextPath}/register">Đăng ký</a>
  </div>
</div>

</body>
</html>
