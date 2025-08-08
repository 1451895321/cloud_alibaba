package com.skywalk.zktx.config;

import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;
import java.util.Properties;

// 表分片算法
public class OrderTableShardingAlgorithm implements StandardShardingAlgorithm<String> {
    
    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<String> shardingValue) {
        String orderNo = shardingValue.getValue();
        int tableIndex = Math.abs(orderNo.hashCode()) % 2;
        return availableTargetNames.stream()
                .filter(each -> each.endsWith(String.valueOf(tableIndex)))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("未找到匹配的表"));
    }

    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, RangeShardingValue<String> shardingValue) {
        return availableTargetNames;
    }


    @Override
    public String getType() {
        return "STANDARD";
    }


    @Override
    public void init(Properties properties) {

    }
}