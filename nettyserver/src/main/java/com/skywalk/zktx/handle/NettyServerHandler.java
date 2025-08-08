package com.skywalk.zktx.handle;

import com.skywalk.zktx.entity.CustomMessage;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@ChannelHandler.Sharable
public class NettyServerHandler extends SimpleChannelInboundHandler<CustomMessage> {

    // 管理所有连接的Channel
    private final ConcurrentMap<String, Channel> channelMap = new ConcurrentHashMap<>();
    
    // 统计连接数
    private final AtomicInteger connectionCount = new AtomicInteger(0);
    
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, CustomMessage msg) throws Exception {
        System.out.printf("[%s] Received: %s\n", ctx.channel().id(), msg.getContent());
        
        // 构建响应
        CustomMessage response = new CustomMessage();
        response.setContent("Echo: " + msg.getContent());
        
        ctx.writeAndFlush(response);
    }
    
    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        String channelId = ctx.channel().id().asShortText();
        channelMap.put(channelId, ctx.channel());
        int count = connectionCount.incrementAndGet();
        System.out.printf("Client connected: %s, Total connections: %d\n", 
                         ctx.channel().remoteAddress(), count);
    }
    
    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        int count = connectionCount.decrementAndGet();
        String channelId = ctx.channel().id().asShortText();
        channelMap.remove(channelId);
        System.out.printf("Client disconnected: %s, Remaining connections: %d\n", 
                         ctx.channel().remoteAddress(), count);
    }
    
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.err.printf("Error in channel %s: %s\n", 
                         ctx.channel().id(), cause.getMessage());
        int count = connectionCount.decrementAndGet();
        String channelId = ctx.channel().id().asShortText();
        channelMap.remove(channelId);
        ctx.close();
    }
    
    // 获取当前连接数
    public int getConnectionCount() {
        return connectionCount.get();
    }

    // 向所有客户端广播消息
    public void broadcast(String message) {
        CustomMessage msg = new CustomMessage();
        msg.setContent(message);

        channelMap.forEach((id, channel) -> {
            if (channel.isActive()) {
                channel.writeAndFlush(msg);
                System.out.println("Sent to " + id + ": " + message);
            } else {
                channelMap.remove(id);
            }
        });
    }
    // 向指定客户端发送消息
    public boolean sendToClient(String channelId, String message) {
        Channel channel = channelMap.get(channelId);
        if (channel != null && channel.isActive()) {
            CustomMessage msg = new CustomMessage();
            msg.setContent(message);
            channel.writeAndFlush(msg);
            return true;
        }
        return false;
    }
}