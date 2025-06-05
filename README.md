Java+AI的医疗智能体项目。
包含prompt，function calling，RAG等Agent智能体应用。

大模型选择：相比于master，dev分支，新增openai规范（包括deepseek）和阿里百炼社区的上百种大模型选择，ollama选用的本地deepseek-r1：7b模型已微调过。

框架变更：springAI->langchain4j

RAG使用混合搜索（向量+全文检索），集成阿里千问的text-embedding-v3向量模型，集成pinecone云存储向量库外挂知识库，实现文本向量维度数字信息、文本内容的检索、切割、转化、存储等功能。

从pinecone中提取与query最相似的embedding（余弦相似度算法计算），提取后的embedding与query提供给大模型，从而降低联网查询的幻觉，提高回复的准确率和提供更多的细节问题。

deepseek-r1：7b模型微调版本本地调试，不做上传。


其他技术：

springboot3+mybatis-plus3+vue3+jdk17+knif4j(4.3.0版本)+redis+mysql+mongodb。

ps：持续更新中

向量数据：
car的向量数据为(4,1,1,5)
![输入图片说明](image.png)