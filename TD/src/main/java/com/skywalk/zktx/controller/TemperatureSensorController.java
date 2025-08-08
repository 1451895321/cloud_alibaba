package com.skywalk.zktx.controller;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.skywalk.zktx.entity.TemperatureSensor;
import com.skywalk.zktx.service.TemperatureSensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@RestController
@RequestMapping("/api/temperature-sensors")
public class TemperatureSensorController {
    @Autowired
    private TemperatureSensorService sensorService;
    
    // 插入数据（自动创建子表）
    @PostMapping
    public ResponseEntity<Void> insertSensorData() {
        TemperatureSensor temperatureSensor = new TemperatureSensor();
        temperatureSensor.setTs(new Timestamp(DateUtil.parse("2025-06-03 16:43:56.813", DatePattern.NORM_DATETIME_MS_PATTERN).getTime()));
        temperatureSensor.setTemperature(0.0F);
        temperatureSensor.setHumidity(0.0F);
        temperatureSensor.setBatteryVoltage(0.0F);
        temperatureSensor.setStatus(0);
        temperatureSensor.setDeviceId("t51");
        temperatureSensor.setLocation("1");
        temperatureSensor.setModel("1");
        temperatureSensor.setManufacturer("1");

        sensorService.insertSensorData(temperatureSensor);
        temperatureSensor.setDeviceId("t50");
        sensorService.insertSensorData(temperatureSensor);
        return ResponseEntity.ok().build();
    }

    // 分页查询特定设备数据
    @GetMapping("/{deviceId}")
    public ResponseEntity<IPage<TemperatureSensor>> getSensorData(
            @PathVariable String deviceId,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime,
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size) {
        
        IPage<TemperatureSensor> result = sensorService.getSensorDataByPage(
            deviceId, startTime, endTime, page, size);
        return ResponseEntity.ok(result);
    }
    
    // 分页查询设备列表
    @GetMapping("/devices")
    public ResponseEntity<IPage<TemperatureSensor>> getDeviceList(
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "1") long page,
            @RequestParam(defaultValue = "10") long size) {
        
        IPage<TemperatureSensor> result = sensorService.getDeviceList(location, page, size);
        return ResponseEntity.ok(result);
    }
    
    // 获取设备最新数据
    @GetMapping("/{deviceId}/latest")
    public ResponseEntity<TemperatureSensor> getLatestData(@PathVariable String deviceId) {
        TemperatureSensor sensor = sensorService.getLatestData(deviceId);
        return ResponseEntity.ok(sensor);
    }
}