package com.skywalk.zktx.handle;

import lombok.Data;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author:lwf
 * @description：信息发布控制类
 * @company:Skywalk
 * @version:1.0
 * @date:2025/6/17 15:21
 */
@Data
public class ContextHandle {

    public static final Map<String, String> CONCURRENT_MAP =
            new ConcurrentHashMap<>();
}
