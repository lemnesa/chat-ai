package com.gec.zhs.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gec.zhs.entity.pojo.Scheduling;
import com.gec.zhs.mapper.SchedulingMapper;
import com.gec.zhs.service.SchedulingService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
@Service
public class SchedulingServiceImpl extends ServiceImpl<SchedulingMapper, Scheduling>
    implements SchedulingService {

    @Override
    public boolean queryList() {


        return false;
    }

    @Override
    public List<Scheduling> queryByDoctorName(String doctorName) {
        return null;
    }
}




