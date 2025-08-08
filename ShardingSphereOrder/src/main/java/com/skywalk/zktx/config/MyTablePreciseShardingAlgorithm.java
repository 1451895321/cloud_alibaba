package com.skywalk.zktx.config;

import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;
import java.util.List;
import java.util.Properties;

public class MyTablePreciseShardingAlgorithm implements StandardShardingAlgorithm<Long> {

    private Properties props = new Properties();

    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<Long> shardingValue) {
        // 根据订单ID分片，例如：order_id % 2 决定使用哪个表
        Long orderId = shardingValue.getValue();
        int tableIndex = (int) (orderId % availableTargetNames.size());
        for (String tableName : availableTargetNames) {
            if (tableName.endsWith(String.valueOf(tableIndex))) {
                return tableName;
            }
        }
        throw new IllegalArgumentException("无法找到匹配的表: " + shardingValue);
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