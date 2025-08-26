package com.gec.zhs.fallback;

import com.gec.zhs.client.DoctorClient;
import com.gec.zhs.entity.dto.AppointmentDto;
import com.gec.zhs.utils.Result;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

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
        return new DoctorClient(){

            @Override
            public Result list() {
                return null;
            }

            @Override
            public Result get(Long id) {
                return null;
            }

            @Override
            public Result update(AppointmentDto appointment) {
                return null;
            }

            @Override
            public Result delete(Long id) {
                return null;
            }

            @Override
            public Result add(AppointmentDto appointment) {
                return null;
            }
        };
    }
}
