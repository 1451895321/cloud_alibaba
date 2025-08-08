package com.skywalk.zktx.config;

import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;
import java.util.List;
import java.util.Properties;

public class MyDbPreciseShardingAlgorithm implements StandardShardingAlgorithm<Long> {

    private Properties props = new Properties();

    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<Long> shardingValue) {
        // 根据用户ID分片，例如：user_id % 2 决定使用哪个数据库
        Long userId = shardingValue.getValue();
        int dbIndex = (int) (userId % availableTargetNames.size());
        for (String dbName : availableTargetNames) {
            if (dbName.endsWith(String.valueOf(dbIndex))) {
                return dbName;
            }
        }
        throw new IllegalArgumentException("无法找到匹配的数据库: " + shardingValue);
    }

    @Override
    public Collection<String> doSharding(Collection<String> collection, RangeShardingValue<Long> rangeShardingValue) {
        return List.of();
    }

    @Override
    public void init(Properties properties) {
        this.props = properties;
    }

    @Override
    public String getType() {
        return "CLASS_BASED";
    }
}