<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hello Struts2</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="container" style="max-width: 720px; padding-top: 60px;">
    <div class="card">
        <h2>第一个 Struts2 程序</h2>
        <p><s:property value="message"/></p>
        <p class="muted">访问路径：/hello.action · 由 HelloAction 处理 · 视图 hello.jsp</p>
        <p><a class="btn" href="${pageContext.request.contextPath}/login.jsp">前往登录</a></p>
    </div>
</main>
</body>
</html>
