package com.gec.zhs.client;

import com.gec.zhs.entity.dto.AppointmentDto;
import com.gec.zhs.fallback.DoctorClientFallback;
import com.gec.zhs.utils.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-25
 * @description
 */
@Component
@FeignClient(name = "doctor",fallbackFactory = DoctorClientFallback.class,path = "/appointment")
public interface DoctorClient {
    @RequestMapping("/list")
    public Result list();

    @RequestMapping("/get")
    public Result get(Long id);

    @RequestMapping("/update")
    public Result update(AppointmentDto appointment);

    @RequestMapping("/delete")
    public Result delete(Long id);

    @RequestMapping("/add")
    public Result add(AppointmentDto appointment);

}
