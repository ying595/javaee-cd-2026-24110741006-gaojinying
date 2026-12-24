<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Health Check</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="container" style="max-width: 640px; padding-top: 60px;">
    <div class="card">
        <h2><span class="badge badge-ok">UP</span> 应用健康检查</h2>
        <div class="kv"><span>应用</span><strong>Struts2Demo · 短视频器材租赁与排期</strong></div>
        <div class="kv"><span>状态</span><strong>RUNNING</strong></div>
        <div class="kv"><span>器材数量</span><strong><s:property value="equipmentCount"/></strong></div>
        <div class="kv"><span>订单数量</span><strong><s:property value="orderCount"/></strong></div>
        <div class="kv"><span>检查时间</span><strong><s:property value="checkTime"/></strong></div>
        <div class="kv"><span>技术栈</span><strong>JavaEE 8 (javax.*) / Tomcat 9 / Servlet 4.0</strong></div>
    </div>
</main>
</body>
</html>
