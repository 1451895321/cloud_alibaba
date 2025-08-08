package com.skywalk.zktx.config;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.stream.ChunkedWriteHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WebSocketChannelInitializer extends ChannelInitializer<SocketChannel> {

    @Autowired
    private GroupWebSocketHandler webSocketHandler;

    @Autowired
    private WebSocketHandshakeHandler webSocketHandshakeHandler;
    
    @Autowired
    private WebSocketMessageHandler webSocketMessageHandler;


    @Override
    protected void initChannel(SocketChannel ch) throws Exception {
        ch.pipeline().addLast(
                new HttpServerCodec(),
                new ChunkedWriteHandler(),
                new HttpObjectAggregator(65536),
//                new WebSocketServerProtocolHandler("/ws", null, true),
                // WebSocket 协议处理器，注意路径要与客户端一致
                webSocketHandshakeHandler,
                new WebSocketServerProtocolHandler(
                        "/ws",  // WebSocket 路径
                        null,   // 子协议
                        true,   // 允许扩展
                        65536,  // 最大帧大小
                        false,  // 不验证请求头
                        true    // 允许mask mismatch
                ),

                webSocketMessageHandler
        );
        System.out.println("WebSocket ChannelPipeline initialized");
    }
}