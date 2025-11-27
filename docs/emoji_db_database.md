# emoji_db 数据库

## 表清单

| 表名             | 表注释     |
| ---------------- | ---------- |
| course           | 课程表     |
| course_selection | 选课关系表 |
| emoji_record     | 表情记录表 |
| user             | 用户表     |

## course（课程表）

| 字段名       | 字段注释   | 数据类型 | 长度 | 可空 | 默认值            | 完整类型     |
| ------------ | ---------- | -------- | ---- | ---- | ----------------- | ------------ |
| id           | 课程代码   | bigint   | NULL | NO   | NULL              | bigint       |
| course_code  | 课程名称   | varchar  | 20   | NO   | NULL              | varchar(100) |
| course_name  | 授课教师ID | bigint   | NULL | NO   | NULL              | bigint       |
| teacher_id   | 授课教师ID | varchar  | 20   | NO   | NULL              | varchar(20)  |
| semester     | 学期       | datetime | NULL | YES  | CURRENT_TIMESTAMP | datetime     |
| created_time |            | bigint   | NULL | NO   | NULL              | bigint       |

## course_selection（选课关系表）

| 字段名     | 字段注释 | 数据类型 | 长度 | 可空 | 默认值 | 完整类型 |
| ---------- | -------- | -------- | ---- | ---- | ------ | -------- |
| student_id | 学生ID   | bigint   | NULL | NO   | NULL   | bigint   |
| course_id  | 课程ID   | bigint   | NULL | NO   | NULL   | bigint   |

## emoji_record（表情记录表）

| 字段名            | 字段注释   | 数据类型 | 长度 | 可空 | 默认值            | 完整类型    |
| ----------------- | ---------- | -------- | ---- | ---- | ----------------- | ----------- |
| id                |            | bigint   | NULL | NO   | NULL              | bigint      |
| anonymous_user_id | 匿名用户ID | varchar  | 64   | NO   | NULL              | varchar(64) |
| course_id         | 课程ID     | bigint   | NULL | NO   | NULL              | bigint      |
| email_type        | 课程时间段 | datetime | NULL | NO   | NULL              | varchar(20) |
| session_time      | 课程时间段 | datetime | NULL | NO   | NULL              | datetime    |
| submitted_time    | 提交时间   | datetime | NULL | YES  | CURRENT_TIMESTAMP | datetime    |

## user（用户表）

| 字段名       | 字段注释       | 数据类型 | 长度 | 可空 | 默认值            | 完整类型                         |
| ------------ | -------------- | -------- | ---- | ---- | ----------------- | -------------------------------- |
| id           |                | bigint   | NULL | NO   | NULL              | bigint                           |
| username     | 用户名         | varchar  | 50   | NO   | NULL              | varchar(50)                      |
| password     | 加密密码       | varchar  | 100  | NO   | NULL              | varchar(100)                     |
| salt         | 盐值           | varchar  | 50   | NO   | NULL              | varchar(50)                      |
| role         | 角色           | enum     | 7    | NO   | NULL              | enum('STURNT','TEACHER','ADMIN') |
| real_name    | 真实姓名       | varchar  | 80   | YES  | NULL              | varchar(50)                      |
| student_id   | 学号（仅学生） | varchar  | 20   | YES  | NULL              | varchar(20)                      |
| created_time |                | datetime | NULL | YES  | CURRENT_TIMESTAMP | datetime                         |
| updated_time |                | datetime | NULL | YES  | CURRENT_TIMESTAMP | datetime                         |