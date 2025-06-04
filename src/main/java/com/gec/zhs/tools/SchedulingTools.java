package com.gec.zhs.tools;

import com.gec.zhs.entity.pojo.Scheduling;
import com.gec.zhs.service.SchedulingService;
import com.gec.zhs.utils.Result;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-04
 * @description
 */
@Component
public class SchedulingTools {

    @Autowired
    private SchedulingService schedulingService;

    @Tool(name = "查询排班信息", value = "查询排班信息，并返回给用户")
    public Result<List<Scheduling>> queryScheduling(){
        return Result.ok(schedulingService.queryListByPage());
    }


}
