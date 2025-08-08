package com.skywalk.zktx.config;

import org.apache.shardingsphere.sharding.algorithm.sharding.inline.InlineShardingAlgorithm;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.util.Collection;
import java.util.Properties;

// 数据库分片算法
public class OrderDatabaseShardingAlgorithm implements StandardShardingAlgorithm<Long> {
    
    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<Long> shardingValue) {
        Long userId = shardingValue.getValue();
        long dbIndex = userId % 2;
        return availableTargetNames.stream()
                .filter(each -> each.endsWith(String.valueOf(dbIndex)))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("未找到匹配的数据源"));
    }

    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, RangeShardingValue<Long> shardingValue) {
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