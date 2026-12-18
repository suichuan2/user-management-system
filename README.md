# 用户管理系统（前后端分离全栈项目）

## 📌 项目简介
本项目是一个基于 Spring Boot 3 + Vue 3 的前后端分离用户管理系统，实现了用户注册、登录、JWT 鉴权以及用户信息的增删改查（CRUD）功能。

## 🛠️ 技术栈
- **后端**：Java 17 / Spring Boot 3.0 / MyBatis-Plus / MySQL 8 / JWT (jjwt) / Maven
- **前端**：Vue 3 / Vite / Axios / HTML+CSS
- **测试工具**：IDEA HTTP Client

## ✨ 核心功能
1. **统一响应封装**：自定义泛型 `Result<T>` 返回格式，规范前后端交互。
2. **JWT 登录鉴权**：用户登录后签发 Token，自定义拦截器校验请求头中的 `Authorization`，未授权返回 401。
3. **CORS 跨域处理**：通过 `CorsFilter` 解决前后端分离跨域及 OPTIONS 预检请求问题。
4. **用户 CRUD**：支持用户注册、登录、查询列表、修改、删除。
5. **前端联调**：Vue3 + Axios 实现登录状态持久化（localStorage）及列表渲染。

## 🚀 本地运行说明
1. 创建 MySQL 数据库 `demo_db`，执行 `sql/init.sql` 建表。
2. 修改 `backend/src/main/resources/application.properties` 中的数据库账号密码。
3. 启动后端：运行 `DemoApplication.java`（默认端口 8080）。
4. 启动前端：进入 `frontend` 目录，执行 `npm install` 然后 `npm run dev`（默认端口 5173）。