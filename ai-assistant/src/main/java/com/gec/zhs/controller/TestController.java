package com.gec.zhs.controller;

import com.gec.zhs.assistant.AiAssistant;
import com.gec.zhs.client.DoctorClient;
import com.gec.zhs.config.PropertiesConfig;
import com.gec.zhs.entity.dto.AppointmentDto;
import com.gec.zhs.utils.Result;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Properties;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-18
 * @description
 */
@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private QwenChatModel qwenChatModel;

    @Autowired
    private PropertiesConfig propertiesConfig;

    @RequestMapping("/chat")
    public String chat(@RequestParam(value ="message") String message) {
        return qwenChatModel.chat(message);
    }

    @RequestMapping("/chat2")
    public String chat2() {
        System.out.println("baseUrl:"+propertiesConfig.baseUrl);
        return propertiesConfig.baseUrl;
    }

    @RequestMapping("test")
    private String test(){
        return "test";
    }


    @Autowired
    private AiAssistant aiAssistant;

    @RequestMapping("/chat3")
    public String chat3(@RequestParam(value ="message") String message) {
        return aiAssistant.agentChat(21,message);
    }

    @Autowired
    private DoctorClient doctorClient;

    @RequestMapping("/chat4")
    public Result<AppointmentDto> chat4(@RequestParam(value ="message") String message) {
        Result<AppointmentDto> appointmentDtoResult = doctorClient.get(1L);
        AppointmentDto data = appointmentDtoResult.getData();
        return Result.ok(data);
    }
}
