package com.skywalk.zktx.controller;

import com.skywalk.zktx.entity.CustomMessage;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/netty")
public class NettyTestController {
    
    @Autowired
    private ChannelFuture channelFuture;
    
    @PostMapping("/send")
    public String sendMessage(@RequestBody String message) {
        Channel channel = channelFuture.channel();
        if (channel.isActive()) {
            CustomMessage customMessage = new CustomMessage();
            customMessage.setContent(message);
            channel.writeAndFlush(customMessage);
            return "Message sent";
        }
        return "Channel not active";
    }
}