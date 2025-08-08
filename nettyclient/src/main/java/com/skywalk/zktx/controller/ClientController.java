package com.skywalk.zktx.controller;

import com.skywalk.zktx.handle.NettyClientHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/client")
public class ClientController {
    
    @Autowired
    private NettyClientHandler clientHandler;
    
    // 向服务端发送消息
    @PostMapping("/send")
    public String sendToServer(@RequestBody String message) {
        clientHandler.sendToServer(message);
        return "Message sent to server: " + message;
    }
}