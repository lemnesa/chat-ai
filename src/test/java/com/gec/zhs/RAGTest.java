package com.gec.zhs;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.FileSystems;
import java.nio.file.PathMatcher;
import java.util.List;

@SpringBootTest(classes = ChatApplication.class)
public class RAGTest {
    @Test
    public void testReadDocument() {
        //使用FileSystemDocumentLoader读取指定目录下的知识库文档
        //并使用默认的文档解析器TextDocumentParser对文档进行解析
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\测试.txt");
        String text = document.text();
        System.out.println(text);

        //加载全部文档
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\测试.txt", new TextDocumentParser());
        documents.forEach(t->{
            System.out.println(t.metadata());
            System.out.println(t.text());
        });

        //加载.txt后缀的文档
        PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.txt");
        List<Document> documents1 = FileSystemDocumentLoader.loadDocuments("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\测试.txt", pathMatcher, new TextDocumentParser());
        documents1.forEach(t->{
            System.out.println(t.metadata());
            System.out.println(t.text());
        });


    }
}