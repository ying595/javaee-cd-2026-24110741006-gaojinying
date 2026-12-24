# JavaEE 8 + Tomcat 9 基线，禁止替换为 tomcat:10 (JakartaEE 9+)
FROM tomcat:9.0-jdk8-temurin

ENV TZ=Asia/Shanghai \
    APP_CONTEXT=Struts2Demo

# Tomcat 9 默认 webapps 下已有 ROOT，删除自带示例加速启动
RUN rm -rf /usr/local/tomcat/webapps/ROOT \
    && rm -rf /usr/local/tomcat/webapps/docs \
    && rm -rf /usr/local/tomcat/webapps/examples \
    && rm -rf /usr/local/tomcat/webapps/host-manager \
    && rm -rf /usr/local/tomcat/webapps/manager

COPY target/Struts2Demo.war /usr/local/tomcat/webapps/Struts2Demo.war

EXPOSE 8080

# 健康检查：部署后 curl /Struts2Demo/health.action 应返回 UP
HEALTHCHECK --interval=30s --timeout=5s --start-period=20s \
  CMD curl -fsS http://localhost:8080/Struts2Demo/health.action | grep -q "UP" || exit 1

CMD ["catalina.sh", "run"]
