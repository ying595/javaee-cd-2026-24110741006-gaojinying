<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="page-head">
    <div>
        <h1>器材分类统计（JSTL/EL 改造示例）</h1>
        <p class="sub">本页使用 JSTL 核心标签 c:forEach / c:if / c:choose 完成循环输出与条件判断，无 Java 脚本片段。</p>
    </div>
    <a class="btn" href="${pageContext.request.contextPath}/equipment-list.action">返回台账</a>
</div>

<div class="card">
    <table class="grid">
        <thead>
        <tr>
            <th>类别</th>
            <th>器材数量</th>
            <th>可用数量</th>
            <th>平均日租金</th>
            <th>库存情况</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${stats}" var="st" varStatus="row">
            <tr>
                <td><c:out value="${st.category}"/></td>
                <td><c:out value="${st.count}"/></td>
                <td><c:out value="${st.rentable}"/></td>
                <td>￥<c:out value="${st.avgRateText}"/></td>
                <c:choose>
                    <c:when test="${st.rentable > 0}">
                        <td><span class="badge badge-ok">可租赁</span></td>
                    </c:when>
                    <c:otherwise>
                        <td><span class="badge badge-warn">全部占用/维护</span></td>
                    </c:otherwise>
                </c:choose>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
