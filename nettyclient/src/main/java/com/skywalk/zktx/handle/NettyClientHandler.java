package com.skywalk.zktx.handle;

import com.skywalk.zktx.entity.CustomMessage;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@ChannelHandler.Sharable
public class NettyClientHandler extends SimpleChannelInboundHandler<CustomMessage> {
    private Channel channel;
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, CustomMessage msg) throws Exception {
        System.out.println("Server response: " + msg.getContent());
    }
    
    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        this.channel = ctx.channel();
        // 连接建立后发送认证消息
        CustomMessage authMsg = new CustomMessage();
        authMsg.setContent("AUTH:client01");
        ctx.writeAndFlush(authMsg);
        
        // 定时发送心跳
//        ctx.executor().scheduleAtFixedRate(() -> {
//            CustomMessage heartbeat = new CustomMessage();
//            heartbeat.setContent("HEARTBEAT");
//            ctx.writeAndFlush(heartbeat);
//        }, 0, 10, TimeUnit.SECONDS);
    }
    
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.err.println("Client error: " + cause.getMessage());
        ctx.close();
    }

    // 向服务端发送消息
    public void sendToServer(String message) {
        if (channel != null && channel.isActive()) {
            CustomMessage msg = new CustomMessage();
            msg.setContent(message);
            channel.writeAndFlush(msg);
        } else {
            throw new IllegalStateException("Channel is not active");
        }
    }
}