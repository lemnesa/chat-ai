package com.gec.zhs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gec.zhs.entity.pojo.Appointment;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
public interface AppointmentService extends IService<Appointment> {

    Appointment queryOne(Appointment appointment);
}
