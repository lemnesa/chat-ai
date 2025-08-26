package com.gec.zhs.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gec.zhs.entity.Appointment;
import com.gec.zhs.service.AppointmentService;
import com.gec.zhs.utils.Result;
import com.github.xiaoymin.knife4j.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-26
 * @description
 */
@RestController
@RequestMapping("/appointment")
public class AppointmentController {


    @Autowired
    private AppointmentService appointmentService;

    @RequestMapping("/add")
    public Result<Boolean> add(Appointment appointment){
        boolean save = appointmentService.save(appointment);
        return Result.ok(save);
    }

    @RequestMapping("/delete")
    public Result<Boolean> delete(Long id){
        boolean remove = appointmentService.removeById(id);
        return Result.ok(remove);
    }

    @RequestMapping("/update")
    public Result<Boolean> update(Appointment appointment){
        boolean update = appointmentService.updateById(appointment);
        return Result.ok(update);
    }


    @RequestMapping("/get")
    public Result<Appointment> get(Long id){
        Appointment appointment = appointmentService.getById(id);
        return Result.ok(appointment);
    }

    @RequestMapping("/list")
    public Result<List<Appointment> > list(){
        return Result.ok(appointmentService.list());
    }

    @RequestMapping("/queryOne")
    public Result<List<Appointment> > query(Appointment appointment){
        LambdaQueryWrapper<Appointment> eq = new LambdaQueryWrapper<Appointment>()
                .eq(StrUtil.isNotBlank(appointment.getUsername()), Appointment::getUsername, appointment.getUsername())
                .eq(StrUtil.isNotBlank(appointment.getDepartment()), Appointment::getDepartment, appointment.getDepartment())
                .eq(StrUtil.isNotBlank(appointment.getIdCard()), Appointment::getIdCard, appointment.getIdCard())
                        .last("limit 1");
        Appointment one = appointmentService.getOne(eq);
        return Result.ok(one);
    }


}
