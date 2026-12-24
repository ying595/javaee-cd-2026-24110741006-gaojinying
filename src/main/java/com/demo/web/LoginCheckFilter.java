package com.demo.web;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * 实验三：登录检查过滤器。
 * 拦截所有 *.action 请求，未登录访问业务功能时跳转登录页。
 * 放行规则：登录、注册、注销、Hello、健康检查等公开入口。
 */
public class LoginCheckFilter implements Filter {

    private static final List<String> WHITE_LIST = Arrays.asList(
            "hello", "login", "login2", "register", "logout", "health");

    @Override
    public void init(FilterConfig filterConfig) {
        System.out.println("[LoginCheckFilter] init");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getServletPath();
        String actionName = path.substring(path.lastIndexOf('/') + 1);
        int dot = actionName.lastIndexOf('.');
        if (dot > 0) {
            actionName = actionName.substring(0, dot);
        }
        if (WHITE_LIST.contains(actionName)) {
            chain.doFilter(request, response);
            return;
        }
        HttpSession session = req.getSession(false);
        Object user = session == null ? null : session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?from=" + actionName);
            return;
        }
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("[LoginCheckFilter] destroy");
    }
}
