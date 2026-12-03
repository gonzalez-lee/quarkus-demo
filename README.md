# Quarkus 图书管理系统 API

这是一个使用 Quarkus 框架开发的图书管理系统 API，包含图书管理、学生管理和借阅管理功能。

## 功能模块

### 1. 图书管理
- 新增图书
- 查询所有图书
- 根据 ID 查询图书
- 更新图书信息
- 删除图书

### 2. 学生管理
- 新增学生
- 查询所有学生
- 根据 ID 查询学生
- 更新学生信息
- 删除学生

### 3. 借阅管理
- 借阅图书（验证图书和学生有效性）
- 查询所有借阅记录
- 根据 ID 查询借阅记录
- 归还图书
- 删除借阅记录

## API 端点

### 图书管理
- `POST /api/books` - 新增图书
- `GET /api/books` - 查询所有图书
- `GET /api/books/{id}` - 根据 ID 查询图书
- `PUT /api/books/{id}` - 更新图书信息
- `DELETE /api/books/{id}` - 删除图书

### 学生管理
- `POST /api/students` - 新增学生
- `GET /api/students` - 查询所有学生
- `GET /api/students/{id}` - 根据 ID 查询学生
- `PUT /api/students/{id}` - 更新学生信息
- `DELETE /api/students/{id}` - 删除学生

### 借阅管理
- `POST /api/borrows` - 借阅图书
- `GET /api/borrows` - 查询所有借阅记录
- `GET /api/borrows/{id}` - 根据 ID 查询借阅记录
- `PUT /api/borrows/{id}/return` - 归还图书
- `DELETE /api/borrows/{id}` - 删除借阅记录

## 技术栈

- Quarkus 2.13.3.Final
- Hibernate ORM Panache
- H2 数据库
- RESTEasy
- Jackson
- SmallRye OpenAPI (Swagger)

## 运行项目

### 1. 编译项目
```bash
mvn compile
```

### 2. 运行开发服务器
```bash
mvn quarkus:dev
```

### 3. 访问 API
- 应用将在 `http://localhost:8080` 运行
- Swagger UI 可在 `http://localhost:8080/q/swagger-ui/` 访问

## 数据库配置

默认使用 H2 内存数据库：
- URL: jdbc:h2:mem:test
- 用户名: sa
- 密码: sa

## 单元测试

项目包含以下单元测试：
- `BookResourceTest` - 图书管理测试
- `StudentResourceTest` - 学生管理测试
- `BorrowResourceTest` - 借阅管理测试

运行测试：
```bash
mvn test
```
