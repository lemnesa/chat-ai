package com.gec.zhs.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import dev.langchain4j.service.MemoryId;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-24
 * @description
 */
@Component
public class CalculatedTools {

    @Tool(name = "计算两个参数的和"
            , value = "需要接收两个参数，然后进行加法运算，返回double类型")
    public double calculate(
            @ToolMemoryId Integer memoryId,
            @P(value = "参数1") double param1,
            @P(value = "参数2") double param2) {
        System.out.println("memoryId:"+memoryId);
        return param1 + param2;
    }


    @Tool(name="一个数的平方根",value = "需要接受一个参数，double类型的，计算这个数的平方根")
    public double squareRoot(     @ToolMemoryId Integer memoryId,
            @P(value = "参数1") double param1){
        System.out.println("memoryId:"+memoryId);
        return Math.sqrt(param1);
    }
}
