package com.skywalk.zktx.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@TableName("temperature_sensors")
public class TemperatureSensor {
    @TableField("ts")
    private Timestamp ts;
    private Float temperature;
    private Float humidity;
    private Float batteryVoltage;
    private Integer status;
    
    // 标签字段
    @TableField(exist = false)
    private String deviceId;
    @TableField(exist = false)
    private String location;
    @TableField(exist = false)
    private String model;
    @TableField(exist = false)
    private String manufacturer;
}