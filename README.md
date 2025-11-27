# emoji-project

# 介绍
基于 Spring Cloud 和 Vue.js 的学生情绪跟踪系统

# emoji project - 后端服务

## 项目架构
- Spring Boot + Spring Cloud 微服务
- MySQL 数据库
- JWT 认证

## 服务说明
| 服务                | 端口 | 职责               |
| ------------------- | ---- | ------------------ |
| emoji-gateway       | 8080 | API网关、统一认证  |
| emoji-user-service  | 8081 | 用户管理、登录注册 |
| emoji-emoji-service | 8082 | 表情提交、查询统计 |
| emoji-admin-service | 8083 | 系统管理、数据聚合 |
| emoji-common        | -    | 公共组件           |

## API 文档
### 认证接口
- POST /user/register - 用户注册
- POST /user/login - 用户登录

### 表情接口  
- POST /emoji/submit - 提交表情
- GET /emoji/history - 查询历史
- GET /emoji/statistics - 数据统计

### 管理接口
- GET /admin/overview - 系统概览
- GET /admin/users - 用户列表




