# ChatAI

分支介绍：
feature/dev  springboot3+jdk17+langchain4j1.0.0-beta3版本的Agent医疗智能体项目
cloud-dev    升级微服务，使用springcloud2023的版本，解决升级带来的依赖冲突和nacos配置中心引入方式更改，langchain4j升级为1.3.0版本，引入MCP

#### 介绍
spring-AI集成本地ollama部署的deepseek-r1:7b模型开发的聊天对话模型，可以普通聊天，上传文件聊天；拥有聊天记忆和聊天历史记录。

master分支仅为demo，使用内存进行存储会话记忆和聊天历史记录。

dev分支升级成小项目，模拟项目集成SpringAI的场景，使用mysql持久化存储聊天记忆和历史记录。

feature/dev分支升级成Agent智能体项目，Java+AI医疗项目。

#### 软件架构
软件架构说明
master:springboot3.3.4+jdk17+springAI+Redis7+ollama+deepseek-r1:7b
dev:springboot3.3.4+jdk17+springAI+mysql8+redis7+mybatis-plus+ollama+deepseek-r1:7b

feature/dev分支拓展为Java+AI智能体应用项目的项目简介如下：

使用Langchain4j集成本地部ollama部署的deepseek-r1:7b构建agent智能体，可选阿里云百炼的api、符合openai规范的api（包含deepseek），实现RAG、Agent、Function calling等应用

RAG使用混合搜索（向量+全文检索），集成阿里千问的text-embedding-v3向量模型，集成pinecone云存储向量库外挂知识库，实现文本向量维度数字信息、文本内容的检索、切割、转化、存储等功能。

背景是医疗项目，本地的deepseek-r1:7b可选微调版本。

feature-devdev:springboot3.3.4+jdk17+Langchain4j+mysql8+redis7+mybatis-plus+ollama+deepseek-r1:7b+mongodb

ps2:未来说不定会集成MCP
ps3:持续更新ing
