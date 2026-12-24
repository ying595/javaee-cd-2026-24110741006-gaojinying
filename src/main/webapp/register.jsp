<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户注册</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="container" style="max-width: 520px; padding-top: 60px;">
    <div class="card">
        <h2>用户注册</h2>
        <s:if test="hasActionErrors()">
            <div class="alert alert-error"><s:actionerror/></div>
        </s:if>
        <form class="form" action="${pageContext.request.contextPath}/register.action" method="post">
            <div class="field">
                <label>用户名</label>
                <input type="text" name="userInfo.username" required>
            </div>
            <div class="field">
                <label>密码</label>
                <input type="password" name="userInfo.password" required>
            </div>
            <div class="field">
                <label>邮箱</label>
                <input type="text" name="userInfo.email">
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">注册</button>
                <a class="btn" href="${pageContext.request.contextPath}/login.jsp">返回登录</a>
            </div>
        </form>
    </div>
</main>
</body>
</html>
