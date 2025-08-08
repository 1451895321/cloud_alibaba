package com.skywalk.zktx.controller;

import com.skywalk.zktx.handle.NettyServerHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/server")
public class ServerController {
    
    @Autowired
    private NettyServerHandler serverHandler;
    
    // 向所有客户端广播消息
    @PostMapping("/broadcast")
    public String broadcast(@RequestBody String message) {
        serverHandler.broadcast(message);
        return "Broadcast sent: " + message;
    }

    public static void main(String[] args) {

    }
}