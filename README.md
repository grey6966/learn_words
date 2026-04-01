# 背单词应用

一个基于 Java Spring Boot + Vue 3 + MySQL 的全栈背单词应用。

## 功能特性

- 📖 单词卡片3D翻转学习交互
- ✅ 自动记录「认识/不认识」学习状态
- 📝 错词本复习功能
- 📊 学习进度统计可视化展示
- 🎯 智能记录复习次数

## 技术栈

### 后端
- Java 1.8+
- Spring Boot 2.7.15
- Spring Data JPA
- MySQL 8.0
- Lombok

### 前端
- Vue 3 (Composition API)
- Vue Router 4
- Axios
- Vite

## 环境要求

- JDK 8+
- Node.js 16+
- MySQL 8.0+
- Maven 3.6+

## 快速开始

### 1. 数据库初始化

首先确保 MySQL 服务已启动，然后执行初始化脚本：

```bash
mysql -h 127.0.0.1 -u root -proot < sql/init.sql
```

或者在 MySQL 客户端中执行：

```sql
source /Users/grey/Desktop/task-learn-words/sql/init.sql;
```

数据库配置（可在 `backend/src/main/resources/application.yml` 中修改）：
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

后端服务将在 http://localhost:8080/api 启动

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

前端应用将在 http://localhost:3000 启动

## 项目结构

```
task-learn-words/
├── backend/                    # 后端项目
│   ├── src/
│   │   └── main/
│   │       ├── java/com/learnwords/
│   │       │   ├── config/     # 配置类（跨域等）
│   │       │   ├── controller/ # REST 控制器
│   │       │   ├── entity/     # 实体类
│   │       │   ├── repository/ # 数据访问层
│   │       │   ├── service/    # 业务逻辑层
│   │       │   └── LearnWordsApplication.java
│   │       └── resources/
│   │           └── application.yml
│   └── pom.xml
├── frontend/                   # 前端项目
│   ├── src/
│   │   ├── api/               # API 接口封装
│   │   ├── components/        # 公共组件
│   │   ├── router/            # 路由配置
│   │   ├── views/             # 页面组件
│   │   ├── App.vue
│   │   └── main.js
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
├── sql/
│   └── init.sql                # 数据库初始化脚本
└── README.md
```

## API 接口

### 单词相关
- `GET /api/words` - 获取所有单词
- `GET /api/words/{id}` - 根据 ID 获取单词
- `GET /api/words/random?limit=10` - 随机获取单词
- `GET /api/words/unlearned?limit=10` - 获取未学习的单词
- `POST /api/words` - 添加新单词
- `DELETE /api/words/{id}` - 删除单词

### 学习记录相关
- `POST /api/learning/record` - 记录学习结果 {wordId, isKnown}
- `GET /api/learning/statistics` - 获取学习统计数据

### 错词本相关
- `GET /api/wrong-words` - 获取所有错词
- `GET /api/wrong-words/detail` - 获取错词详情（包含单词信息）
- `DELETE /api/wrong-words/{wordId}` - 从错词本移除

## 使用说明

1. **学习页面**：点击单词卡片翻转查看释义，点击「认识」或「不认识」按钮记录学习状态，不认识的单词自动加入错词本
2. **错词本**：查看所有需要复习的单词，标记已掌握后自动从错词本移除
3. **统计页面**：查看学习进度统计，包括已学习、已掌握、待复习单词数量和掌握率

## 数据库表说明

### word（单词表）
- id: 单词ID
- word: 单词
- phonetic: 音标
- definition: 释义
- example: 例句
- created_time/updated_time: 时间戳

### learning_record（学习记录表）
- id: 记录ID
- word_id: 单词ID
- is_known: 是否认识
- review_count: 复习次数
- last_review_time: 最后复习时间

### wrong_word（错词本表）
- id: ID
- word_id: 单词ID
- wrong_count: 错误次数
- added_time: 加入时间
- last_wrong_time: 最后错误时间

## 许可证

MIT License
