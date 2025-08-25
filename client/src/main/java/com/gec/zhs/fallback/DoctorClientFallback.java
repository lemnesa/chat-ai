package com.gec.zhs.fallback;

import com.gec.zhs.client.DoctorClient;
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

        };
    }
}
