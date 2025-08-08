package com.skywalk.zktx.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.skywalk.zktx.entity.TemperatureSensor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;

@Mapper
public interface TemperatureSensorMapper extends BaseMapper<TemperatureSensor> {
    // 自动创建子表并插入数据
    int insertWithAutoCreate(TemperatureSensor sensor);
    
    // 分页查询特定设备数据
    IPage<TemperatureSensor> selectByDeviceId(IPage<TemperatureSensor> page,
                                              @Param("deviceId") String deviceId,
                                              @Param("startTime") LocalDateTime startTime,
                                              @Param("endTime") LocalDateTime endTime);
    
    // 查询设备列表（分页）
    IPage<TemperatureSensor> selectDeviceList(IPage<TemperatureSensor> page,
                                             @Param("location") String location);
}