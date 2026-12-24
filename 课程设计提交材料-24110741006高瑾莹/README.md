# 星拍 · 短视频拍摄设备租赁与排期系统（Struts2Demo）

> 课程：《Java EE 及高级开发课程设计》　姓名：高瑾莹　学号：24110741006　班级：24软工1班
> 仓库命名规范：`javaee-cd-2025-24110741006-高瑾莹`（【待确认】是否已按规范建库并打标签）
> 仓库地址：https://github.com/jinyi-gao/Struts2Demo（据实验八报告；本地 `git log` 与报告不一致，见文末风险点）

## 1. 题目理解与业务背景

面向短视频拍摄团队的**器材租赁与档期管理** Web 系统。管理员维护器材台账（机身、镜头、灯光、收音、稳定器、其它），
按客户发起租赁单，系统自动校验档期冲突、计算租金与押金，完成归还结算（逾期违约金 + 损坏赔偿），
并通过「器材 × 日期」二维排期表查看未来 7/14/21/30 天每台器材的占用情况。

**说明**：本项目的实际业务对象是「短视频拍摄**设备/器材**的租赁与排期」，不是「短视频内容/账号租赁」。
所有文档严格依据当前工作区代码编写，未实现的功能一律标注【待确认/待实现】，不虚构。

## 2. 技术栈（以 `pom.xml` 与 `web.xml` 为准）

| 组件 | 版本 | 说明 |
|---|---|---|
| Java EE 8 | Servlet 4.0 / JSP 2.3 | 仅使用 `javax.servlet.*`，**未使用 `jakarta.*`** |
| JDK | 1.8.0_503（兼容 11） | `maven.compiler.source/target = 8` |
| Tomcat | 9.0.121 | **不使用 Tomcat 10+** |
| Maven | 3.9.14 | `war` 打包，`finalName=Struts2Demo` |
| Struts2 | 2.5.33 | MVC 框架，核心过滤器 `StrutsPrepareAndExecuteFilter` |
| JSTL | 1.2 | 分类统计页 `c:forEach / c:if / c:choose` |
| MySQL | 8.0（xampp MariaDB 10.4 兼容） | `sql/init.sql` 提供器材表 DDL 与数据；**应用主体业务数据存于内存 `DataStore`** |

## 3. 已实现功能（与代码一一对应）

| 编号 | 功能 | 代码位置 |
|---|---|---|
| F1 | 登录 / 注册 / 注销（HttpSession 会话） | `LoginAction1/2`、`RegisterAction`、`LogoutAction`、`UserStore`、`LoginCheckFilter` |
| F2 | 器材台账：检索、新增、编辑、删除、编号唯一性 | `EquipmentAction`、`EquipmentService`、`equipment-list.jsp`、`equipment-form.jsp` |
| F3 | 租赁下单：档期冲突校验、租金/押金计算、状态分流 | `RentalAction.create/save`、`RentalService.rent`、`rental-form.jsp` |
| F4 | 订单列表：检索、状态统计、取消预订 | `RentalAction.list/cancel`、`RentalService.list/cancel`、`rental-list.jsp` |
| F5 | 归还结算：逾期违约金（日租金×1.5/天）+ 损坏赔偿 | `RentalAction.returnForm/doReturn`、`RentalService.returnOrder`、`rental-return.jsp` |
| F6 | 档期排期：器材×日期二维表，7/14/21/30 天 | `ScheduleAction`、`ScheduleService`、`schedule.jsp` |
| F7 | 分类统计（JSTL/EL） | `CategoryStatsAction`、`category-stats.jsp` |
| F8 | 健康检查 `/health.action` | `HealthAction`、`health.jsp` |

**未实现 / 不存在的功能**（不得在答辩中声称已实现）：在线支付与真实资金流转、押金冻结/退还、短信/邮件通知、
用户角色分级（出租方/承租方/管理员 RBAC）、内容审核与举报、评价打分、订单评价、数据库持久化（订单与用户仍为内存）、
Redis 缓存、前端 Vue 工程、Spring Boot 后端。【待确认/待实现】

## 4. 本地运行（他机复现）

```bash
# 1) 环境：JDK 8 + Maven 3.8+ + Tomcat 9（禁用 Tomcat 10+）
mvn -B -DskipTests clean package
# 2) 部署：把 target/Struts2Demo.war 复制到 Tomcat 9 的 webapps/
#    或使用 IDEA Smart Tomcat：部署目录 src/main/webapp，上下文 /Struts2Demo
# 3) 访问：http://localhost:8080/Struts2Demo/login.jsp   (admin / 123456)
# 4) 健康检查：http://localhost:8080/Struts2Demo/health.action
```

数据库初始化（可选，仅用于实验二 JDBC 练习验证）：
```bash
mysql -uroot --default-character-set=utf8mb4 < sql/init.sql
```
Docker 一键部署见 [docs/部署/部署说明.md](docs/部署/部署说明.md)。完整复现步骤见工程内 `DEPLOY.md`。

## 5. 目录说明

```
README.md                  本文件
docs/需求/需求规格说明书.md
docs/设计/架构设计说明书.md
docs/设计/数据库设计说明书.md
docs/设计/接口清单.md
docs/测试/测试用例集.md
docs/测试/测试报告.md
docs/部署/部署说明.md
db/init.sql                sql/init.sql 的交付副本（器材表 DDL 与 6 条数据）
AI_LOG.md                  AI 协作记录
工程总结报告.md
答辩PPT.pptx / 10分钟演示脚本.md / 答辩可能问题+我的回答要点.md
（源码位于工作区 src/main/java、src/main/webapp、src/main/resources，未随本交付包复制）
```

## 6. AI 工具使用声明

依据课程「AI 友好型」规范，本项目在实验四起使用 AI 编程助手 **CodeBuddy**（IDE 内 AI 编程助手，2026.11 版本，
底层模型 Tencent Hunyuan Hy）。用途：样板代码生成、SQL/JSP 片段、报错解释、文档骨架与措辞润色；
**技术栈与版本由本人依据课程硬约束（JavaEE 8 / javax.* / Tomcat 9 / JDK 8）裁定，拒绝了 AI 多次建议的
Spring Boot 3 / Tomcat 10 / jakarta.* 升级**。实质性协作逐条记录于 [AI_LOG.md](AI_LOG.md)。

## 7. 文档元信息

- **对应评分项**：仓库与提交规范（代码过程 15 分）、README 能否支撑他机复现（目标 2）。
- **需要你补充的真实信息**：GitHub 仓库实际地址与 tag（v0.1/v0.2/v0.5/v1.0）、分支与 PR 情况、提交次数按周分布、题目编号与抽题确认单、答辩分组与时段。
- **与代码/数据库可能不一致的风险点**：
  1. 本地 `git log` 仅有 3 条「首次提交：Struts2设备租赁项目」，无 tag、仅 master 分支，且大量文件未跟踪（`git status` 显示 `??`）；实验八报告却写「16 次 commit、最终哈希 d8e4a91」。**两者矛盾，答辩前须以真实 GitHub 仓库为准统一**，否则触发「提交时序/仓库规范」扣分甚至「伪造」质疑。
  2. 本交付包未包含 `src/` 源码副本，实际提交仓库必须把 `src/` 与 `docs/` 一并纳入，否则触发「缺少必备文件」扣分。
  3. README 中「应用主体业务数据存于内存」与评分要点「数据一致性/持久化」存在潜在落差，须在答辩中如实说明并说明 `DataStore` 可替换为 DAO 的设计意图。
