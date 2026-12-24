# DEPLOY.md — 从零复现部署指南

> 适用对象：没有参与开发的同学 / 教师。技术基线固定为 **JavaEE 8（`javax.*`）+ Tomcat 9 + JDK 8 + Maven 3.8+ + MySQL 8**。
> 严禁改用 Tomcat 10+ 或 `jakarta.*` 依赖：Tomcat 10 使用 JakartaEE 9+ 命名空间，本项目 `javax.servlet-api` 将失效。

## 1. 环境前提

| 组件 | 版本 | 验证命令 |
|---|---|---|
| JDK | 1.8.0_503 或 11 | `java -version` |
| Maven | 3.9.14（>=3.8） | `mvn -v` |
| Tomcat | 9.0.121 | 启动日志出现 `Server startup in ... ms` |
| MySQL | 8.0（本机 xampp MariaDB 10.4 兼容） | `mysql -uroot -e "SELECT VERSION();"` |

## 2. 构建 WAR

```bash
git clone <仓库URL> Struts2Demo
cd Struts2Demo
mvn -B -DskipTests clean package
dir target\Struts2Demo.war          # Windows
```

产物：`target/Struts2Demo.war`（约 5 MB），内含 `WEB-INF/lib` 全部依赖与 `WEB-INF/classes/struts.xml`。

## 3. 数据库初始化（可选，实验二使用）

```bash
mysql -uroot --default-character-set=utf8mb4 < sql/init.sql
mysql -uroot -D javaee_demo -e "SELECT id,code,name,daily_rate FROM equipment;"
```

应用主体业务数据存于内存（重启恢复演示数据），数据库脚本用于实验二 JDBC 分层练习的验证。

## 4. 部署方式 A：手动部署到 Tomcat 9（非 IDE，推荐）

```bash
copy /Y target\Struts2Demo.war D:\tomcat\apache-tomcat-9.0.121\webapps\
cd D:\tomcat\apache-tomcat-9.0.121\bin
startup.bat                      # 或 catalina.bat run 查看日志
```

验证：

```bash
curl -i http://localhost:8080/Struts2Demo/health.action
curl -i http://localhost:8080/Struts2Demo/login.jsp
```

## 5. 部署方式 B：Docker（Tomcat 9 官方镜像）

```bash
docker build -t struts2demo:1.0 .
docker run -d --name struts2demo -p 8080:8080 struts2demo:1.0
docker logs -f struts2demo
```

一键启动（应用 + MySQL）：

```bash
docker compose up -d --build
```

## 6. 外部访问验证（非 IDE 证据）

局域网另一台电脑 / 手机浏览器访问：

```
http://<部署机局域网IP>:8080/Struts2Demo/login.jsp       # admin / 123456
http://<部署机局域网IP>:8080/Struts2Demo/health.action    # 应显示 UP / RUNNING
```

若无法访问，检查 Windows 防火墙是否放行 8080、Tomcat `server.xml` 的 Connector 是否监听 `0.0.0.0`。

## 7. 部署后验证清单

- [ ] `/health.action` 返回状态 `UP`，器材数量与订单数量与演示数据一致
- [ ] 登录后 `/equipment-list.action` 显示 11 件器材
- [ ] 新建租赁单后 `/rental-list.action` 能看到新订单，`/schedule.action` 出现占用色块
- [ ] 归还订单后状态变为「已归还」，器材状态回写「可用」
- [ ] 未登录直接访问 `/equipment-list.action` 被 302 重定向到 `/login.jsp`

## 8. 常见故障分支

| 现象 | 原因 | 处理 |
|---|---|---|
| 404 且日志无应用部署行 | WAR 未解压 / 文件名与上下文不一致 | 检查 `webapps/Struts2Demo.war` 与 `webapps/Struts2Demo/`；确认 `finalName` 为 `Struts2Demo` |
| `ClassNotFoundException: javax.servlet.*` | 误用 Tomcat 10+ | 换回 Tomcat 9 |
| 启动报 `Port 8080 already in use` | 端口冲突 | 修改 `conf/server.xml` 的 Connector `port`，或结束占用进程 |
| 页面中文乱码 | JSP 未按 UTF-8 编译 | 已配置 `web.xml` 的 `<jsp-property-group>` 与 `pageEncoding`；清理 `work/` 后重启 |
| 访问所有 `.action` 都跳登录页 | `LoginCheckFilter` 白名单未包含新 Action | 在 `LoginCheckFilter.WHITE_LIST` 中登记公开入口 |
| 数据库连接失败 | 地址/账号/库名不一致 | 按 `sql/init.sql` 重建；本应用主体不依赖数据库可先跳过 |
| 健康检查页 404 | 部署的是旧 WAR | 重新 `mvn package` 并删除 `webapps/Struts2Demo/` 后重启 |
