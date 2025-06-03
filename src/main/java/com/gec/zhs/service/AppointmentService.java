package com.gec.zhs.service;

import com.gec.zhs.entity.pojo.Appointment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
public interface AppointmentService extends IService<Appointment> {

    Appointment queryOne(Appointment appointment);
}
