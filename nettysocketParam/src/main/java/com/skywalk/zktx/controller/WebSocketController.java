package com.skywalk.zktx.controller;

import com.alibaba.fastjson2.JSONObject;
import com.skywalk.zktx.config.WebSocketSessionManager;
import com.skywalk.zktx.service.WebSocketPushService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/ws")
public class WebSocketController {

    @Resource
    private WebSocketPushService pushService;

    @Autowired
    private WebSocketSessionManager webSocketSessionManager;

    // 向指定类型的客户端推送消息
    @PostMapping("/push/{type}")
    public String pushToType(@PathVariable String type, @RequestBody String message) {
        pushService.pushToType(type, message);
        return "消息已推送给类型为 [" + type + "] 的客户端";
    }

    // 广播消息给所有客户端
    @PostMapping("/broadcast")
    public String broadcast(@RequestBody String message) {
        pushService.broadcast(message);
        return "消息已广播给所有客户端";
    }

    // 广播消息给所有客户端
    @PostMapping("/allSession")
    public String allSession() {

        return JSONObject.toJSONString(webSocketSessionManager.sessionGroups);
    }
}