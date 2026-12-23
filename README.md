<div align="center">

# 🧋 naichadian · 云音韵茶线上奶茶销售管理系统

**基于 SSM（Spring + SpringMVC + MyBatis + JSP）的奶茶商城 · 课程设计 / 小组项目**

<img src="https://img.shields.io/badge/Java-8-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="java" />
<img src="https://img.shields.io/badge/Spring-4.2.4-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="spring" />
<img src="https://img.shields.io/badge/MyBatis-3.2.8-C71A36?style=for-the-badge" alt="mybatis" />
<img src="https://img.shields.io/badge/JSP-JSTL-FF5E1A?style=for-the-badge" alt="jsp" />
<img src="https://img.shields.io/badge/MySQL-5.7-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="mysql" />
<img src="https://img.shields.io/badge/Tomcat-8.5%20%2F%209-F8D847?style=for-the-badge&logo=apachetomcat&logoColor=141321" alt="tomcat" />

</div>

## 📖 项目简介

「云音韵茶」线上奶茶销售管理系统，分为 **前台商城** 和 **后台管理** 两部分：顾客可以浏览奶茶、加入购物车、结算下单、管理地址和留言；管理员可以维护奶茶商品、分类、订单、用户、评论和资讯。项目为 SSM + JSP 架构，使用 Salted MD5 存储密码，商品详情接入 UEditor 富文本。

## ✨ 功能模块

### 前台商城（qiantai）

- 🏠 首页轮播、推荐商品、分类导航、新闻资讯
- 🧋 奶茶商品列表、分类筛选、商品详情（富文本图文）
- 🛒 购物车：加入购物车、修改数量、删除、结算
- 📦 提交订单、订单支付（模拟）、我的订单、确认收货、删除订单
- 📍 收货地址管理：新增、修改、设为默认、删除
- 💬 留言板、商品评论 / 评价
- 👤 用户注册、登录（图形验证码）、注销、个人资料修改
- 📰 新闻资讯列表与详情

### 后台管理（admin）

- 🔑 管理员登录 / 注销（`tadmin` 表，Salted MD5 校验）
- 🧋 奶茶商品管理：列表、新增、编辑、删除、上下架/库存、富文本详情
- 🗂 商品分类管理：列表、新增、编辑、删除
- 🧾 订单管理：订单列表、发货、物流信息、评价查看、查看详情
- 👥 用户管理：用户列表、新增、编辑、删除、**冻结 / 解冻**
- ⭐ 评论管理、💬 留言管理
- 📰 新闻资讯管理：列表、新增、编辑、删除
- 👤 管理员管理：账号维护、修改密码

## 🧱 技术栈

| 分类 | 技术 |
| :--- | :--- |
| 后端框架 | Spring 4.2.4、Spring MVC、MyBatis 3.2.8 + mybatis-spring 1.2.2 + mybatis-paginator |
| 视图层 | JSP、JSTL、jQuery 3.4.1、Bootstrap、Layer、UEditor 富文本 |
| 数据库 | MySQL 5.7（`mysql-connector-java 5.1.32`，库名 `ncxsglxt`） |
| 其他 | Jackson 2.9、Log4j、MD5 加盐密码（`MD5Util`） |
| 运行环境 | JDK 8、Tomcat 8.5 / 9（Eclipse / IDEA 动态 Web 项目，无 Maven） |

## 📁 目录结构

```text
naichadian-ssm/
├── ncxsglxt.sql                     # 数据库脚本（含结构 + 完整测试数据）
├── 说明.txt                         # 原作者备注（默认管理员账号）
├── lib/                             # 部分额外依赖 jar
├── src/
│   ├── com/controller/              # 13 个控制器：前台 IndexController、Cartitem、Orderinfo、Pinglun、Liuyan 等；后台 Tadmin、Userinfo、Category、Goods 等
│   ├── com/service/ + impl/         # 业务层
│   ├── com/mapper/                  # MyBatis Mapper 接口 + XML
│   ├── com/model/                   # 实体：Goods、Category、Cartitem、Orderinfo、Orderitem、Userinfo、Tadmin、Addressinfo、Pinglun、Liuyan、Newsinfo
│   ├── com/util/                    # MD5Util、CodeUtil、ListUtil、PageBean
│   ├── db.properties                # 数据库连接配置
│   ├── mybatis/ sqlMapConfig.xml
│   └── spring/                      # applicationContext-*.xml + mvc-dispatcher-servlet.xml
└── WebContent/
    ├── qiantai/                     # 前台 JSP 页面
    ├── admin/                       # 后台 JSP 页面
    ├── common/ css/ js/ images/ ueditor/ upload/
    └── WEB-INF/                     # web.xml + lib（61 个依赖 jar）
```

## 🚀 快速开始

### 1. 准备环境

- JDK 8
- Tomcat 8.5 / 9.x
- MySQL 5.7（MySQL 8 需更换驱动 jar 为 8.x）
- Eclipse 或 IDEA（导入为动态 Web 项目）

### 2. 创建数据库并导入

脚本不含建库语句，先建库再导入：

```sql
CREATE DATABASE `ncxsglxt` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

然后将根目录的 `ncxsglxt.sql` 导入 `ncxsglxt` 库（已包含 11 张表及完整测试数据）。

### 3. 修改数据库配置

编辑 `src/db.properties`：

```properties
jdbc.driver=com.mysql.jdbc.Driver
jdbc.url=jdbc:mysql://127.0.0.1:3306/ncxsglxt?characterEncoding=utf-8
jdbc.username=root
jdbc.password=root
```

### 4. 启动项目

- **Eclipse**：导入为 Existing Project（`.project` / `.classpath` 已保留）→ 配置自己的 Tomcat → 部署 `ncxsglxt` 工程。
- **IDEA**：以 Eclipse 项目导入（或新建 Web 项目指定 `WebContent` 为 Web 资源目录、`src` 为源码目录、`WebContent/WEB-INF/lib` 为依赖），配置 Tomcat 9 Artifact 部署。

上下文为 `/ncxsglxt`，访问：

| 入口 | 地址 |
| :--- | :--- |
| 前台首页 | http://localhost:8080/ncxsglxt/ （`web.xml` 默认页 `/qiantai/default.jsp`） |
| 后台登录 | http://localhost:8080/ncxsglxt/admin/login.jsp |

> 接口统一走 `*.action` 后缀（`web.xml` 中 DispatcherServlet 映射为 `*.action`）。

### 5. 测试账号

| 角色 | 账号 | 密码 |
| :--- | :--- | :--- |
| 后台管理员 | `admin` | `123456` |
| 前台用户 | `user01` / `user02` | `123456` |

> 密码在数据库中以加盐 MD5 形式存储（`MD5Util.generateSaltPassword`），直接查看数据库无法看到明文。

## ⚠️ 注意事项 / 已知问题

- 这是一个 **2022–2023 年的课程小组项目**（配套有小组答辩 PPT），技术栈为 Spring 4 + JSP + UEditor，适合学习 SSM 完整业务或作为课程作业参考，**不建议直接作为毕业设计提交**。
- 原 `Desktop/project/naichadian` 目录中源码不完整（缺少部分 Controller / Mapper）；本仓库使用的是同一项目的完整备份版本（含 61 个 Java 源文件与完整的 `admin` 页面、最新的数据库脚本），已剔除 `classes/`、`build/` 等编译产物。
- 支付流程（`pay.jsp` / `paysuccess.jsp`）为模拟支付，未接入真实支付通道。
- UEditor 上传目录为 `WebContent/upload/`，`ueditor/jsp/config.json` 中的路径可按需调整。
- 仓库已剔除 `build/`、`classes/` 编译产物与 IDE 配置，保留 `WEB-INF/lib` 依赖 jar 便于直接运行。

## 📜 声明

- 本项目为个人在校期间的课程练习整理存档，**仅供学习交流**，请勿用于商业用途。
- 项目中的页面模板、UEditor 等第三方资源遵循各自开源协议，版权归原作者所有；如有侵权请联系删除。

## ☕ 支持一下

<p align="center">
  <i>代码不易，如果这个项目帮到了你，欢迎请我喝杯咖啡、给我加个油 ⚡</i>
</p>

<p align="center">
  <img src="./assets/reward-code.png" width="190" alt="微信赞赏码" />
</p>

<p align="center">
  <sub>📱 微信扫一扫 · 金额随意 · 感谢每一份支持 💛</sub>
</p>

---

<div align="center"><sub>整理自早期课程练习 · 仓库维护：<a href="https://github.com/zcs44944">zcs44944</a></sub></div>
