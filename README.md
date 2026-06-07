# 番茄医疗助手

基于 LangChain4j 的医疗智能对话系统，支持流式问答、RAG 知识检索、多轮记忆与智能挂号。

## 项目结构

```
AIAssistant-fanqie/
├── fanqie/                  # 前端 Vue3 + Vite
└── java-ai-langchain4j/     # 后端 Spring Boot + LangChain4j
```

## 环境要求

| 组件 | 版本要求 |
|------|----------|
| JDK | 17+ |
| Maven | 3.8+ |
| Node.js | 18+ |
| MySQL | 8.0+ |
| MongoDB | 4.4+ |
| 阿里云 DashScope | 通义千问 + text-embedding-v3 |
| Pinecone | 向量数据库账号 |

## 快速开始

### 1. 配置密钥（必做）

```bash
cd java-ai-langchain4j/src/main/resources
copy application-local.properties.example application-local.properties
```

编辑 `application-local.properties`，填入你的 API Key 和数据库密码：

```properties
DASHSCOPE_API_KEY=你的阿里云API密钥
PINECONE_API_KEY=你的Pinecone密钥
spring.datasource.password=你的MySQL密码
```

> `application-local.properties` 已被 `.gitignore` 忽略，不会提交到 Git。

### 2. 初始化数据库

```bash
mysql -u root -p --default-character-set=utf8mb4 < java-ai-langchain4j/sql/schema.sql
```

脚本会创建 `guiguxiaozhi` 库和 `fanqie` 表，并导入 3 条示例预约数据。

### 3. 导入 RAG 知识库（可选）

将医疗知识文档（md/pdf）放入 Pinecone 向量库。可参考测试类 `EmbeddingTest.java` 中的导入逻辑，或自行准备 `knowledge/` 目录下的文档。

### 4. 启动后端

```bash
cd java-ai-langchain4j
mvn spring-boot:run
```

后端默认运行在 http://localhost:8080

### 5. 启动前端

```bash
cd fanqie
npm install
npm run dev
```

前端默认运行在 http://localhost:5173，API 请求通过 Vite 代理转发到后端。

## 上传 GitHub 注意事项

- **不要提交** `application-local.properties`（已在 .gitignore 中）
- **不要提交** `target/`、`node_modules/` 目录
- 上传前建议**轮换**所有 API Key（DashScope、Pinecone）
- 提交前执行检查：`git grep -i "sk-"` 和 `git grep -i "pcsk_"` 应无结果

## 技术栈

**后端：** Spring Boot 3、LangChain4j、通义千问、Pinecone、MongoDB、MySQL、MyBatis-Plus、WebFlux

**前端：** Vue 3、Vite、Element Plus、Axios
