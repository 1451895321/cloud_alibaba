package com.skywalk.zktx.config;

import com.alibaba.fastjson2.JSONObject;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;


@Slf4j
@Service
public class WebSocketSessionManager {
    // 按类型分组存储 Channel
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, Channel>> sessionGroups = new ConcurrentHashMap<>();

    // 添加会话到指定类型分组
    public void addSession(String type, Channel channel) {
        sessionGroups.computeIfAbsent(type, k -> new ConcurrentHashMap<>())
                .put(channel.id().asLongText(), channel);
        log.info(JSONObject.toJSONString(sessionGroups));
    }

    // 从分组移除会话
    public void removeSession(String type, Channel channel) {
        ConcurrentHashMap<String, Channel> group = sessionGroups.get(type);
        if (group != null) {
            group.remove(channel.id().asLongText());
            if (group.isEmpty()) {
                sessionGroups.remove(type);
            }
        }
        log.info(JSONObject.toJSONString(sessionGroups));
    }

    // 向指定类型的所有客户端发送消息
    public void sendMessage(String type, String message) {
        sessionGroups.getOrDefault(type, new ConcurrentHashMap<>())
                .values()
                .forEach(channel -> {
                    if (channel.isActive()) {
                        channel.writeAndFlush(new TextWebSocketFrame(message));
                    }
                });
    }

    // 广播消息给所有客户端
    public void broadcastMessage(String message) {
        sessionGroups.values().forEach(group -> {
            group.values().forEach(channel -> {
                if (channel.isActive()) {
                    channel.writeAndFlush(new TextWebSocketFrame(message));
                }
            });
        });
    }
}