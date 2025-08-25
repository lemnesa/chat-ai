package com.gec.zhs.tools;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-24
 * @description
 */
@Component
public class CalculatedTools {

    @Tool
    public String calculate(String expression) {
        return "计算结果为：" + expression;
    }
}
