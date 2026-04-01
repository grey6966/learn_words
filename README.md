# 📚 背单词应用 - Learn Words

基于 **Spring Boot + Vue 3 + MySQL** 的全栈背单词应用

## ✨ 功能特性

- 🎯 **单词卡片翻转学习** - 3D翻转效果，先看单词再看释义
- ✅ **学习状态记录** - 自动记录"认识/不认识"的学习状态
- 📖 **错词本复习** - 自动收集错题，支持针对性复习和移除
- 📊 **进度统计展示** - 环形进度条、统计面板、饼图数据可视化

## 🏗️ 技术栈

### 后端
- Java 11
- Spring Boot 2.7.18
- MyBatis-Plus 3.5.3.1
- MySQL 8.0

### 前端
- Vue 3 (Composition API)
- Vite
- Vue Router 4
- Axios
- Chart.js + vue-chartjs

## 🚀 启动步骤

### 1. 数据库初始化

确保本地MySQL 8.0已启动，然后执行SQL脚本：

```bash
# 方式1: 使用MySQL命令行
mysql -h127.0.0.1 -uroot -proot < backend/src/main/resources/schema.sql

# 方式2: 在MySQL客户端手动执行 source /path/to/schema.sql
```

数据库配置信息：
- 地址：127.0.0.1:3306
- 数据库：learn_words
- 用户名：root
- 密码：root

### 2. 启动后端服务

```bash
cd backend

# Maven构建并启动
mvn clean install
mvn spring-boot:run
```

后端服务将在 `http://localhost:8080` 启动

### 3. 启动前端服务

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端服务将在 `http://localhost:3000` 启动

## 📁 项目结构

```
task-learn-words/
├── backend/                    # Spring Boot后端
│   ├── src/main/java/
│   │   └── com/learnwords/
│   │       ├── common/         # 通用类
│   │       ├── controller/     # 控制器
│   │       ├── dto/            # 数据传输对象
│   │       ├── entity/         # 实体类
│   │       ├── mapper/         # MyBatis Mapper
│   │       ├── service/        # 业务逻辑
│   │       ├── vo/             # 视图对象
│   │       └── LearnWordsApplication.java  # 启动类
│   └── src/main/resources/
│       ├── schema.sql          # 数据库初始化脚本
│       └── application.yml     # 配置文件
├── frontend/                   # Vue 3前端
│   ├── src/
│   │   ├── api/                # API接口
│   │   ├── router/             # 路由配置
│   │   ├── views/              # 页面组件
│   │   ├── App.vue             # 根组件
│   │   ├── main.js             # 入口文件
│   │   └── style.css           # 全局样式
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
└── README.md
```

## 🔌 API接口

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/words/study | 获取待学习的单词列表 |
| GET | /api/words/error | 获取错词本单词列表 |
| POST | /api/words/study | 提交学习结果 |
| GET | /api/words/progress | 获取学习进度统计 |
| GET | /api/words/list | 获取所有单词 |

## 🎮 使用说明

1. **学习单词**
   - 点击单词卡片翻转查看释义
   - 点击"✅ 认识"或"❌ 不认识"按钮提交学习结果
   - 系统自动记录学习状态

2. **错词复习**
   - 在"错词本"页面查看所有标记为"不认识"的单词
   - 点击"✅ 已掌握"将单词从错词本移除

3. **查看进度**
   - 在"学习进度"页面查看总体完成率
   - 查看学习分布饼图和各项统计数据

---

**祝您学习愉快！🎉**
