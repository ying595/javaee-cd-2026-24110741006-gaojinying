<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>欢迎页面</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="topbar">
    <div class="topbar-inner">
        <div class="brand"><span class="logo">SP</span><span>星拍器材 · 租赁与排期</span></div>
        <nav class="nav">
            <a href="${pageContext.request.contextPath}/equipment-list.action">器材台账</a>
            <a href="${pageContext.request.contextPath}/rental-list.action">租赁订单</a>
            <a href="${pageContext.request.contextPath}/schedule.action">档期排期</a>
            <a href="${pageContext.request.contextPath}/category-stats.action">分类统计</a>
            <a class="nav-cta" href="${pageContext.request.contextPath}/logout.action">注销退出</a>
        </nav>
    </div>
</header>
<main class="container">
    <div class="card">
        <h2>登录成功！</h2>
        <!--EL表达式读取值栈-->
        <p>欢迎您，${username}！</p>
        <!--Struts2 标签 OGNL 表达式读取值栈-->
        <p>欢迎您，<s:property value="username"/>！</p>
        <!--实体对象方式读取（LoginAction1 方式下无 userInfo 对象，输出为空）-->
        <p>欢迎您，${userInfo.username}！</p>
        <p><a class="btn btn-primary" href="${pageContext.request.contextPath}/equipment-list.action">进入器材台账</a></p>
    </div>
</main>
<footer class="footer">短视频拍摄设备租赁与排期系统 · JavaEE 8 / javax.* · Tomcat 9</footer>
</body>
</html>
