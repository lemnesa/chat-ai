package com.gec.zhs.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gec.zhs.entity.pojo.Scheduling;
import com.gec.zhs.service.SchedulingService;
import com.gec.zhs.mapper.SchedulingMapper;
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
    implements SchedulingService{

    @Override
    public List<Scheduling> queryList(Scheduling scheduling) {
        LambdaQueryWrapper<Scheduling> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Scheduling::getIsDeleted, 0);
        queryWrapper.eq(Scheduling::getScheduling, null);
        queryWrapper.eq(Scheduling::getDate, null);
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Scheduling> queryByDoctorName(String doctorName) {
        if (StrUtil.isNotBlank(doctorName)) {
            LambdaQueryWrapper<Scheduling> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(Scheduling::getIsDeleted, 0);
            queryWrapper.eq(Scheduling::getDoctorName, doctorName);
            List<Scheduling> schedulingList = baseMapper.selectList(queryWrapper);
            System.out.println(schedulingList);
            return schedulingList;
        }
        return null;
    }

    @Override
    public List<Scheduling> queryListByPage() {
        LambdaQueryWrapper<Scheduling> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Scheduling::getIsDeleted, 0);
        Page<Scheduling> schedulingPage = new Page<>(1, 10);
        return baseMapper.selectPage(schedulingPage, queryWrapper).getRecords();
    }

}




