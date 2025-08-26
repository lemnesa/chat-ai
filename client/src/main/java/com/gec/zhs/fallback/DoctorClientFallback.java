package com.gec.zhs.fallback;

import com.gec.zhs.client.DoctorClient;
import com.gec.zhs.entity.dto.AppointmentDto;
import com.gec.zhs.utils.Result;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-25
 * @description
 */
@Component
public class DoctorClientFallback implements FallbackFactory<DoctorClient> {
    @Override
    public DoctorClient create(Throwable cause) {
        System.out.println("=== 熔断器触发降级逻辑 ===");
        System.out.println("异常类型: " + (cause != null ? cause.getClass().getName() : "null"));
        System.out.println("异常信息: " + (cause != null ? cause.getMessage() : "null"));
        if (cause != null && cause.getCause() != null) {
            System.out.println("根本原因: " + cause.getCause().getClass().getName() + " - " + cause.getCause().getMessage());
        }
        System.out.println("==========================");
        
        return new DoctorClient(){

            @Override
            public Result list() {
                return Result.fail().message("DoctorClient-list接口调用失败，走降级流程");
            }

            @Override
            public Result get(Long id) {
                return Result.fail().message("DoctorClient-get接口调用失败，走降级流程 - 异常: " + (cause != null ? cause.getMessage() : "未知异常"));
            }

            @Override
            public Result<Boolean> update(AppointmentDto appointment) {
                return Result.fail().message("DoctorClient-update接口调用失败，走降级流程");
            }

            @Override
            public Result<Boolean> delete(Long id) {
                return Result.fail().message("DoctorClient-delete接口调用失败，走降级流程");
            }

            @Override
            public Result<Boolean> add(AppointmentDto appointment) {
                return Result.fail().message("DoctorClient-add接口调用失败，走降级流程");
            }

            @Override
            public Result<AppointmentDto> queryOne(AppointmentDto appointment) {
                return Result.fail().message("DoctorClient-queryOne接口调用失败，走降级流程");
            }
        };
    }
}
