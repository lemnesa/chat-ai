package com.gec.zhs.service;

import com.gec.zhs.entity.pojo.Scheduling;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
public interface SchedulingService extends IService<Scheduling> {

    List<Scheduling> queryList(Scheduling scheduling);

    List<Scheduling> queryByDoctorName(String doctorName);
    List<Scheduling> queryListByPage();

}
