package com.gec.zhs.controller;

import com.gec.zhs.entity.Appointment;
import com.gec.zhs.service.AppointmentService;
import com.gec.zhs.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public Result add(Appointment appointment){
        boolean save = appointmentService.save(appointment);
        return Result.ok(save);
    }

    @RequestMapping("/delete")
    public Result delete(Long id){
        boolean remove = appointmentService.removeById(id);
        return Result.ok(remove);
    }

    @RequestMapping("/update")
    public Result update(Appointment appointment){
        boolean update = appointmentService.updateById(appointment);
        return Result.ok(update);
    }


    @RequestMapping("/get")
    public Result get(Long id){
        Appointment appointment = appointmentService.getById(id);
        return Result.ok(appointment);
    }

    @RequestMapping("/list")
    public Result list(){
        return Result.ok(appointmentService.list());
    }


}
