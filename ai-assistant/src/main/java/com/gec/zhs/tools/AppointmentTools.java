package com.gec.zhs.tools;

import com.gec.zhs.client.DoctorClient;
import com.gec.zhs.entity.dto.AppointmentDto;
import com.gec.zhs.utils.Result;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-26
 * @description
 */
@Component
public class AppointmentTools {

    @Autowired
    private DoctorClient doctorClient;
    @Tool(name = "预约挂号", value = "根据参数，先执行工具方法queryDepartment查询是否可预约,并直接给用户回答是否可预约，并让用户确认所有预约信息，用户确认后再进行预约," +
            "如果用户预约的时候没有指定医生，从pinecone存储的RAG向量库拿出一个存入sql")
    public Result<String>bookAppointment(AppointmentDto appointmentDto){
        Result<AppointmentDto> appointmentDtoResult = doctorClient.get(appointmentDto.getId());
        AppointmentDto data = appointmentDtoResult.getData();
        if (data == null) {
            data.setId(null);//防止大模型幻觉设置了id
            if (doctorClient.add(appointmentDto).getData()) {
                return Result.ok("预约成功，并返回预约详情");
            } else {
                return Result.fail("预约失败");
            }
        }
        return Result.ok("您在相同的科室和时间已有预约");
    }
    @Tool(name = "取消预约挂号", value = "根据参数，查询预约是否存在，如果存在则删除预约记录并返回取消预约成功，否则返回取消预约失败")
    public Result<String> cancelAppointment(AppointmentDto appointment) {
        AppointmentDto appointmentDB = doctorClient.queryOne(appointment).getData();
        if (appointmentDB != null) {
            //删除预约记录
            if (doctorClient.delete(appointmentDB.getId()).getData()) {
                return Result.ok("取消预约成功");
            } else {
                return Result.fail("取消预约失败");
            }
        }
        //取消失败
        return Result.fail("您没有预约记录，请核对预约科室和时间");
    }

}
