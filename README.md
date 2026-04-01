# 背单词应用

一个基于 Java Spring Boot + Vue 3 + MySQL 的全栈背单词应用。

## 功能特性

- 📖 单词卡片翻转学习
- ✅ 自动记录「认识/不认识」状态
- 📝 错词本复习功能
- 📊 学习进度统计展示
- 🎓 三级学习进度（不认识 → 认识 → 已掌握）

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL 8.0

### 前端
- Vue 3
- Vue Router 4
- Axios
- Vite

## 环境要求

- JDK 17+
- Node.js 16+
- MySQL 8.0+
- Maven 3.6+

## 快速开始

### 1. 数据库初始化

首先确保 MySQL 服务已启动，然后执行初始化脚本：

```bash
mysql -u root -p < init.sql
```

或者在 MySQL 客户端中执行：

```sql
source /path/to/init.sql;
```

数据库配置（可在 `backend/src/main/resources/application.properties` 中修改）：
- 地址：127.0.0.1:3306
- 用户名：root
- 密码：root
- 数据库名：learn_words

### 2. 启动后端服务

进入后端目录：

```bash
cd backend
```

使用 Maven 编译并运行：

```bash
mvn clean install
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 3. 启动前端服务

打开新终端，进入前端目录：

```bash
cd frontend
```

安装依赖：

```bash
npm install
```

启动开发服务器：

```bash
npm run dev
```

前端应用将在 http://localhost:5173 启动

## 项目结构

```
task-learn-words/
├── backend/                    # 后端项目
│   ├── src/
│   │   └── main/
│   │       ├── java/com/learnwords/
│   │       │   ├── config/     # 配置类
│   │       │   ├── controller/ # REST 控制器
│   │       │   ├── entity/     # 实体类
│   │       │   ├── repository/ # 数据访问层
│   │       │   ├── service/    # 业务逻辑层
│   │       │   └── LearnWordsApplication.java
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
├── frontend/                   # 前端项目
│   ├── src/
│   │   ├── api/               # API 接口
│   │   ├── components/        # 组件
│   │   ├── router/            # 路由配置
│   │   ├── views/             # 页面组件
│   │   ├── App.vue
│   │   └── main.js
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
├── init.sql                    # 数据库初始化脚本
└── README.md
```

## API 接口

### 单词相关

- `GET /api/words` - 获取所有单词
- `GET /api/words/with-progress` - 获取所有单词及进度
- `GET /api/words/{id}` - 根据 ID 获取单词
- `GET /api/words/{id}/progress` - 获取单词学习进度
- `POST /api/words/{id}/know` - 标记为认识
- `POST /api/words/{id}/dont-know` - 标记为不认识
- `GET /api/words/wrong` - 获取错词列表
- `GET /api/words/statistics` - 获取学习统计数据

## 使用说明

1. **首页**：查看学习进度和统计数据
2. **开始学习**：进入单词卡片学习模式，点击卡片翻转查看释义，点击「认识」或「不认识」记录学习状态
3. **错词本**：查看所有标记为「不认识」的单词，可以重新标记为已记住

## 学习状态说明

- **不认识 (UNKNOWN)**：初次学习或标记为不认识
- **认识 (KNOW)**：标记一次认识
- **已掌握 (MASTERED)**：连续标记两次认识

## 许可证 

MIT License
