package com.gec.zhs.utils;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import dev.langchain4j.service.MemoryId;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description 工具类，function calling
 */
@Component
public class CalculatorTools {
    @Tool
    double sum(
            @ToolMemoryId Long memoryId,
            @P(value = "第一个加数",required = true) double a,
            @P(value = "第二个加数",required = true) double b) {
        System.out.println("调用加法运算");
        System.out.println(memoryId);
        return a + b;
    }
    @Tool(name = "平方根运算")
    double squareRoot(
            @ToolMemoryId Long memoryId,
            @P(value = "参数") double x) {
        System.out.println("调用平方根运算");
        System.out.println(memoryId);
        return Math.sqrt(x);
    }
}
