# ChatAI

#### 介绍
spring-AI集成本地ollama部署的deepseek-r1:7b模型开发的聊天对话模型，可以普通聊天，上传文件聊天；拥有聊天记忆和聊天历史记录。

master分支仅为demo，使用内存进行存储会话记忆和聊天历史记录。

dev分支升级成小项目，模拟项目集成SpringAI的场景，使用mysql持久化存储聊天记忆和历史记录。

#### 软件架构
软件架构说明
master:springboot3.3.4+jdk17+springAI+Redis7+ollama+deepseek-r1:7b
dev:springboot3.3.4+jdk17+springAI+mysql8+redis7+mybatis-plus+ollama+deepseek-r1:7b
