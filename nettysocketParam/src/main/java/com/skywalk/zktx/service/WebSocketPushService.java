package com.skywalk.zktx.service;

import com.skywalk.zktx.config.WebSocketSessionManager;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;


@Service
public class WebSocketPushService {

    @Resource
    private WebSocketSessionManager sessionManager;

    // 向指定类型的客户端推送消息
    public void pushToType(String type, String message) {
        sessionManager.sendMessage(type, message);
    }

    // 广播消息给所有客户端
    public void broadcast(String message) {
        sessionManager.broadcastMessage(message);
    }
}