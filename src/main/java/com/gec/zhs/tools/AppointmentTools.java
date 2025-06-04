package com.gec.zhs.tools;

import cn.hutool.core.util.StrUtil;
import com.gec.zhs.entity.pojo.Appointment;
import com.gec.zhs.entity.pojo.Scheduling;
import com.gec.zhs.service.AppointmentService;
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
 * @date 2025-06-03
 * @description function calling 调用预约业务实现
 */
@Component
public class AppointmentTools {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private SchedulingService schedulingService;


    @Tool(name = "预约挂号", value = "根据参数，先执行工具方法queryDepartment查询是否可预约,并直接给用户回答是否可预约，并让用户确认所有预约信息，用户确认后再进行预约。如果用户没有提供具体的医生姓名，请从向量存储中找到一位医生。")
    public Result<String> bookAppointment(Appointment appointment) {
        Appointment appointmentDB = appointmentService.queryOne(appointment);
        if (appointmentDB == null) {
            appointment.setId(null);//防止大模型幻觉设置了id
            if (appointmentService.save(appointment)) {
                return Result.ok("预约成功，并返回预约详情");
            } else {
                return Result.fail("预约失败");
            }
        }
        return Result.ok("您在相同的科室和时间已有预约");
    }

    @Tool(name = "取消预约挂号", value = "根据参数，查询预约是否存在，如果存在则删除预约记录并返回取消预约成功，否则返回取消预约失败")
    public Result<String> cancelAppointment(Appointment appointment) {
        Appointment appointmentDB = appointmentService.queryOne(appointment);
        if (appointmentDB != null) {
            //删除预约记录
            if (appointmentService.removeById(appointmentDB.getId())) {
                return Result.ok("取消预约成功");
            } else {
                return Result.fail("取消预约失败");
            }
        }
        //取消失败
        return Result.fail("您没有预约记录，请核对预约科室和时间");
    }

    @Tool(name = "查询是否有号源", value = "根据科室名称，日期，时间和医生查询是否有号源，并返回给用户")
    public Result<Boolean> queryDepartment(
            @P(value = "科室名称") String name,
            @P(value = "日期") String date,
            @P(value = "时间，可选值：上午、下午") String time,
            @P(value = "医生名称", required = false) String doctorName
    ) {
        System.out.println("查询是否有号源");
        System.out.println("科室名称：" + name);
        System.out.println("日期：" + date);
        System.out.println("时间：" + time);
        System.out.println("医生名称：" + doctorName);

        Scheduling scheduling = new Scheduling();
        scheduling.setDoctorName(doctorName);
        scheduling.setName(name);
        scheduling.setDate(date);
        scheduling.setScheduling(time);

        //注释掉业务逻辑实现，使用RAG检索增强
        //RAG->如果用户没有提供具体的医生姓名，请从向量存储中找到一位医生。
//        if (StrUtil.isBlank(doctorName)) {
//            List<Scheduling> schedulingList = schedulingService.queryList(scheduling);
//            if (schedulingList.isEmpty()) {
//                return Result.fail(false);
//            } else return Result.ok(true);
//        }
//        if (StrUtil.isNotBlank(doctorName)) {
//            List<Scheduling> schedulingList = schedulingService.queryByDoctorName(doctorName);
//            if (schedulingList.isEmpty()) {
//                return Result.fail(false);
//            } else return Result.ok(true);
//        }
        return Result.ok(true);
    }


}
