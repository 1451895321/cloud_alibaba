package com.skywalk.zktx.config;

import com.skywalk.zktx.entity.CustomDecoder;
import com.skywalk.zktx.entity.CustomEncoder;
import com.skywalk.zktx.handle.NettyClientHandler;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NettyClientConfig {
    
    @Value("${netty.server.host:localhost}")
    private String host;
    
    @Value("${netty.server.port:8080}")
    private int port;
    
    @Bean(destroyMethod = "shutdownGracefully")
    public EventLoopGroup eventLoopGroup() {
        return new NioEventLoopGroup();
    }
    
    @Bean
    public Bootstrap bootstrap(EventLoopGroup eventLoopGroup, 
                             NettyClientHandler clientHandler
                             ) {
        return new Bootstrap()
                .group(eventLoopGroup)
                .channel(NioSocketChannel.class)
                .handler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    protected void initChannel(SocketChannel ch) throws Exception {
                        ChannelPipeline pipeline = ch.pipeline();
                        pipeline.addLast(new CustomDecoder());
                        pipeline.addLast(new CustomEncoder());
                        pipeline.addLast(clientHandler);
                    }
                });
    }
    
    @Bean
    public ChannelFuture channelFuture(Bootstrap bootstrap) throws InterruptedException {
        return bootstrap.connect(host, port).sync();
    }
}