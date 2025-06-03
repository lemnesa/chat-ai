package com.gec.zhs;

import com.gec.zhs.entity.pojo.Appointment;
import com.gec.zhs.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
@SpringBootTest
class AppointmentServiceTest {
    @Autowired
    private AppointmentService appointmentService;

    @Test
    void testSave() {
        Appointment appointment = new Appointment();
        appointment.setUsername("张三");
        appointment.setIdCard("123456789012345678");
        appointment.setDepartment("内科");
        appointment.setDate("2025-06-03");
        appointment.setTime("上午");
        appointment.setDoctorName("张医生");
        appointmentService.save(appointment);
    }

    @Test
    void testGetOne() {
        Appointment appointment = new Appointment();
        appointment.setUsername("张三");
        appointment.setIdCard("123456789012345678");
        appointment.setDepartment("内科");
        appointment.setDate("2025-06-03");
        appointment.setTime("上午");
        Appointment appointmentDB = appointmentService.queryOne(appointment);
        System.out.println(appointmentDB);
    }

    @Test
    void testRemoveById() {
        appointmentService.removeById(4L);
    }
}