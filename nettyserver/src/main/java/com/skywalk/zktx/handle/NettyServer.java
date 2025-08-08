package com.skywalk.zktx.handle;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

@Component
public class NettyServer implements ApplicationListener<ContextRefreshedEvent> {
    
    @Autowired
    private ServerBootstrap serverBootstrap;
    
    @Autowired
    private EventLoopGroup bossGroup;
    
    @Autowired
    private EventLoopGroup workerGroup;
    
    @Value("${netty.port:8080}")
    private int port;
    
    private ChannelFuture channelFuture;
    
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        try {
            channelFuture = serverBootstrap.bind(port).sync();
            System.out.println("Netty server started on port: " + port);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Failed to start Netty server", e);
        }
    }
    
    @PreDestroy
    public void stop() throws InterruptedException {
        if (channelFuture != null) {
            channelFuture.channel().close().sync();
        }
        bossGroup.shutdownGracefully();
        workerGroup.shutdownGracefully();
        System.out.println("Netty server stopped");
    }
}