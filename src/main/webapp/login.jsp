<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户登录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="container" style="max-width: 520px; padding-top: 60px;">
    <div class="card">
        <h2>用户登录 · 星拍器材租赁与排期系统</h2>
        <s:if test="hasActionErrors()">
            <div class="alert alert-error"><s:actionerror/></div>
        </s:if>
        <s:if test="hasActionMessages()">
            <div class="alert alert-success"><s:actionmessage/></div>
        </s:if>
        <form class="form" action="${pageContext.request.contextPath}/login.action" method="post">
            <div class="field">
                <label>用户名</label>
                <input type="text" name="username" placeholder="admin 或注册用户" required>
            </div>
            <div class="field">
                <label>密码</label>
                <input type="password" name="password" required>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">登录</button>
                <a class="btn" href="${pageContext.request.contextPath}/register.jsp">没有账号？去注册</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
