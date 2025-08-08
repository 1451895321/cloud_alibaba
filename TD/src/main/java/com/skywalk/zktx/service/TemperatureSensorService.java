package com.skywalk.zktx.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.skywalk.zktx.entity.TemperatureSensor;
import com.skywalk.zktx.mapper.TemperatureSensorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TemperatureSensorService {
    @Autowired
    private TemperatureSensorMapper sensorMapper;
    
    // 插入数据（自动创建子表）
    public void insertSensorData(TemperatureSensor sensor) {
        sensorMapper.insertWithAutoCreate(sensor);
    }
    
    // 分页查询特定设备数据
    public IPage<TemperatureSensor> getSensorDataByPage(String deviceId, 
                                                       LocalDateTime startTime,
                                                       LocalDateTime endTime,
                                                       long current, long size) {
        Page<TemperatureSensor> page = new Page<>(current, size);
        return sensorMapper.selectByDeviceId(page, deviceId, startTime, endTime);
    }
    
    // 分页查询设备列表
    public IPage<TemperatureSensor> getDeviceList(String location,
                                                  long current, long size) {
        Page<TemperatureSensor> page = new Page<>(current, size);
        return sensorMapper.selectDeviceList(page, location);
    }
    
    // 查询设备最新数据
    public TemperatureSensor getLatestData(String deviceId) {
        QueryWrapper<TemperatureSensor> wrapper = new QueryWrapper<>();
        wrapper.last("WHERE tbname = '" + deviceId + "' ORDER BY ts DESC LIMIT 1");
        return sensorMapper.selectOne(wrapper);
    }
}