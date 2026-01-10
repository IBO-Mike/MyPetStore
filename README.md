# MyPetStore（Web应用开发技术期末作业）

一个基于 **Java Web（Servlet + JSP + JDBC）** 的课程实验项目，实现了基础的电商浏览、登录、购物车与订单等等流程。

---

## 项目简介

本项目是一个简化版的宠物商店系统，主要用于学习和实践：

- Java Web 基本开发流程  
- Servlet / JSP 的协作方式  
- JDBC 对数据库的操作 
- DAO / Service / Web 的 MVC 分层结构  
- Session 在 Web 应用中的使用  

前端以 JSP + CSS 为主，后端采用原生 Servlet。

---

## 技术栈

### 后端
- Java 21
- Servlet
- JDBC + MySQL
- ajax + jQuery

### 前端
- JSP
- HTML / CSS
- JavaScript

### 服务器
- Apache Tomcat 9

---

## 项目结构说明

```text
MyPetStore
├── src
│   └── csu.web.mypetstore
│       ├── domain        # 实体类
│       ├── persistance   # 接口
│       │   └── impl      # 实现类
│       ├── service       # 业务逻辑层
│       └── web
│           └── servlet   # 各功能 Servlet
├── web
│   ├── WEB-INF
│   │   ├── jsp           # JSP 页面
│   │   └── web.xml       # XML 配置
│   ├── images            # 图片资源
│   ├── css               # CSS 样式
│   └── js                # ajax实现
│   └── index.html        # 主页面
└── README.md
```

---

## 实现功能

- 用户注册与登录
- 用户信息展示与修改
- 商品浏览
- 商品列表与商品详情
- 购物车功能
- 订单创建流程

---

## 数据库配置

数据库使用 **MySQL**，要编辑的配置文件位于：

```
src/csu/web/mypetstore/persistance/DBUtil.java
```

需要根据本地环境修改以下配置：

```java
private static final String URL = "jdbc:mysql://localhost:3306/你的数据库名称";
private static final String USERNAME = "root";
private static final String PASSWORD = "你的数据库密码";
```

并提前导入项目所需的数据库表结构与测试数据。详见 [实验一-2-项目初始化和Git](bilibili.com/video/BV1JG4y1b7ZJ/)

---

## 运行方式

1. 使用 IntelliJ IDEA 打开项目  
2. 配置 Tomcat 服务器 ([Apache Tomcat 官网](https://tomcat.apache.org/)) 
3. 确保数据库配置正确  
4. 部署项目到 Tomcat  
5. 在浏览器中访问：

```
http://localhost:8080/MyPetStore
```

---

## 注意

- 本项目 **未使用 Spring / MyBatis**
- 所有数据库操作均通过 **JDBC** 完成
- 图片路径、Banner 路径等在 **DAO 层** 做了统一规范化处理
- 重点在于理解结构与流程，而不是追求“现代化”技术栈