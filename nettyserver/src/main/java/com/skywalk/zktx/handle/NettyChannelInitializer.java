package com.skywalk.zktx.handle;

import com.skywalk.zktx.entity.CustomDecoder;
import com.skywalk.zktx.entity.CustomEncoder;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.timeout.IdleStateHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NettyChannelInitializer extends ChannelInitializer<SocketChannel> {
    
    @Autowired
    private NettyServerHandler nettyServerHandler; // 单例注入

    @Autowired
    private HeartbeatHandler heartbeatHandler;

    
    @Override
    protected void initChannel(SocketChannel ch) throws Exception {
        ChannelPipeline pipeline = ch.pipeline();
        
        // 添加自定义编解码器
        pipeline.addLast(new CustomDecoder());
        pipeline.addLast(new CustomEncoder());
        // 添加业务处理器（单例共享）
        pipeline.addLast(nettyServerHandler);
        
        // 可选：添加空闲检测
        pipeline.addLast(new IdleStateHandler(30, 0, 0));
//        pipeline.addLast(heartbeatHandler);
    }
}