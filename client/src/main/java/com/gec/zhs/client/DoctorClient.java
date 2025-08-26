package com.gec.zhs.client;

import com.gec.zhs.entity.dto.AppointmentDto;
import com.gec.zhs.fallback.DoctorClientFallback;
import com.gec.zhs.utils.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-25
 * @description
 */
@Component
@FeignClient(name = "doctor", contextId = "doctor", fallbackFactory = DoctorClientFallback.class, path = "/appointment")
public interface DoctorClient {
    @RequestMapping("/list")
    public Result<List<AppointmentDto>> list();

    @RequestMapping("/get")
    public Result<AppointmentDto> get(Long id);

    @RequestMapping("/update")
    public Result<Boolean> update(AppointmentDto appointment);

    @RequestMapping("/delete")
    public Result<Boolean> delete(Long id);

    @RequestMapping("/add")
    public Result<Boolean> add(AppointmentDto appointment);
    @RequestMapping("/queryOne")
    Result<AppointmentDto> queryOne(AppointmentDto appointment);
}
