# Novel Website System

基于 Spring Boot 的小说网站 REST API 系统。

## 技术栈

- Java 21 + Spring Boot 3.4
- Spring Data JPA + H2 Database（内嵌，无需安装）
- RESTful API 设计
- Maven 构建

## 快速启动

### 前提条件
- JDK 21+
- Maven 3.8+

### 运行

```bash
mvn spring-boot:run
```

启动后访问：http://localhost:8081
H2 控制台：http://localhost:8081/h2-console

## API 接口

### 用户管理
| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /api/users/register | 用户注册 |
| POST | /api/users/login | 用户登录 |
| GET | /api/users | 获取所有用户 |

### 分类管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/categories | 获取所有分类 |

### 小说管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/novels | 获取所有小说 |
| GET | /api/novels/{id} | 获取小说详情 |
| POST | /api/novels | 新增小说 |
| PUT | /api/novels/{id} | 更新小说 |
| DELETE | /api/novels/{id} | 删除小说 |
| GET | /api/novels/search?keyword=xxx | 搜索小说 |
| GET | /api/novels/category/{id} | 按分类浏览 |

### 章节管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/novels/{id}/chapters | 获取小说所有章节 |
| GET | /api/novels/{id}/chapters/{chId} | 获取章节内容 |
| POST | /api/novels/{id}/chapters | 新增章节 |

### 收藏管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/favorites/user/{id} | 获取用户收藏 |
| POST | /api/favorites | 添加收藏 |
| DELETE | /api/favorites | 取消收藏 |

## 数据模型

- User（用户）：用户名、密码、昵称
- Category（分类）：名称、描述
- Novel（小说）：标题、作者、描述、分类、状态、字数
- Chapter（章节）：所属小说、标题、序号、正文内容
- Favorite（收藏）：用户与小说的收藏关系
