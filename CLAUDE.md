# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

这是一个基于Spring Boot 3.4.7的Java Web应用 - tlias智能学习辅助系统，使用Maven多模块架构。项目采用分层架构设计，包含完整的部门管理、员工管理、班级管理、学员管理等功能模块。

## 项目结构

这是一个Maven多模块项目，结构如下：

```
javaweb-tlias/
├── tlias-parent/          # 父工程，统一管理依赖版本
├── tlias-pojo/           # 实体类模块
├── tlias-utils/          # 工具类模块
├── tlias-web-management/ # Web管理模块(启动模块)
└── api接口文档.md        # API接口文档
```

## 核心技术栈

- **框架**: Spring Boot 3.4.7, Java 21
- **数据库**: MySQL 8.0 + MyBatis 3.0.4
- **分页**: PageHelper 1.4.7
- **认证**: JWT (jjwt 0.9.1)
- **云存储**: 阿里云OSS 3.17.4
- **工具**: Lombok 1.18.34

## 常用开发命令

### 构建和运行
```bash
# 进入web管理模块
cd tlias-web-management

# 使用Maven构建项目
mvn clean compile

# 运行项目(在tlias-web-management目录下)
mvn spring-boot:run

# 或者直接运行主类
java -cp target/classes com.example.TliasWebManagementApplication
```

### 数据库操作
```bash
# 导入数据库结构和初始数据
mysql -u root -p < src/main/resources/sql/01_schema.sql
mysql -u root -p < src/main/resources/sql/02_data.sql
```

## 架构模式

### 分层架构
- **Controller层**: 处理HTTP请求和响应 ([`controller/`](tlias-web-management/src/main/java/com/example/controller))
- **Service层**: 业务逻辑处理 ([`service/`](tlias-web-management/src/main/java/com/example/service))
- **Mapper层**: 数据访问层 ([`mapper/`](tlias-web-management/src/main/java/com/example/mapper))
- **POJO层**: 实体类定义 ([`tlias-pojo/`](tlias-pojo/src/main/java/com/example/pojo))

### 核心功能模块
1. **用户认证**: JWT令牌认证，通过TokenInterceptor拦截器实现
2. **AOP日志**: 使用@LogOperation注解记录操作日志和登录日志
3. **全局异常处理**: GlobalExceptionHandler统一处理业务异常
4. **文件上传**: 阿里云OSS集成，支持图片上传
5. **数据统计**: 员工/学员/班级的统计分析

### 数据库设计
主要数据表：
- `dept`: 部门表
- `emp`: 员工表
- `emp_expr`: 员工工作经历表
- `clazz`: 班级表
- `student`: 学员表
- `operate_log`: 操作日志表
- `emp_login_log`: 员工登录日志表

## 开发规范

### 统一响应格式
所有API接口使用统一的Result响应格式：
```java
Result.success(data)  // 成功响应
Result.error(msg)     // 失败响应
```

### 分页查询
使用PageResult进行分页数据封装，配合PageHelper插件。

### 日志记录
重要操作使用@LogOperation注解自动记录操作日志。

### JWT认证
除登录接口外，所有接口需要在请求头中携带token进行认证。

## 配置信息

### 数据库配置
- 数据库: tlias
- 连接地址: localhost:3306
- 默认账号: root/1234

### 阿里云OSS配置
- 区域: cn-beijing
- Bucket: zzh-javaweb-ai-tlias

## API文档
详细的API接口文档请参考项目根目录下的 [`api接口文档.md`](api接口文档.md)

## 注意事项

1. 项目使用Java 21，确保开发环境JDK版本匹配
2. 首次运行需要先创建数据库并导入SQL脚本
3. 阿里云OSS配置需要根据实际情况修改application.yml
4. 默认员工密码为123456，可在数据库中修改