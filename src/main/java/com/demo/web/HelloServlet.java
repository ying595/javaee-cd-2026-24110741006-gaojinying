package com.demo.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 实验一：原生 Servlet 演示，观察生命周期与请求响应模型。
 * 访问路径：/hello-servlet?name=xxx
 */
@WebServlet(name = "helloServlet", urlPatterns = "/hello-servlet", loadOnStartup = 1)
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    public void init() throws ServletException {
        System.out.println("[HelloServlet] init() 生命周期：初始化，仅执行一次");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        System.out.println("[HelloServlet] service() 生命周期：收到 " + req.getMethod()
                + " 请求 " + req.getRequestURI());
        super.service(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "同学";
        }
        String now = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang=\"zh-CN\"><head><meta charset=\"UTF-8\">");
        out.println("<title>/hello-servlet 输出</title>");
        out.println("<link rel=\"stylesheet\" href=\"" + req.getContextPath() + "/css/style.css\"></head>");
        out.println("<body>");
        out.println("<main class=\"container\" style=\"max-width:720px;padding-top:50px\"><div class=\"card\">");
        out.println("<h2>Servlet /hello 响应结果</h2>");
        out.println("<p>你好，" + name + "！欢迎使用 JavaEE 8 Servlet。</p>");
        out.println("<p>当前服务器时间：" + now + "</p>");
        out.println("<p class=\"muted\">请求方式：GET · 映射：@WebServlet(\"/hello-servlet\") · 编码：UTF-8</p>");
        out.println("</div></main></body></html>");
        System.out.println("[HelloServlet] doGet() 已输出响应，name=" + name);
    }

    @Override
    public void destroy() {
        System.out.println("[HelloServlet] destroy() 生命周期：应用卸载 / Tomcat 停止");
    }
}
