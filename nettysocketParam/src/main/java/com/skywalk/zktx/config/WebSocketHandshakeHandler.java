package com.skywalk.zktx.config;// handler/WebSocketHandshakeHandler.java
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.util.AttributeKey;
import io.netty.util.ReferenceCountUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@ChannelHandler.Sharable
public class WebSocketHandshakeHandler extends SimpleChannelInboundHandler<FullHttpRequest> {


    @Autowired
    private WebSocketSessionManager sessionManager;
    
    private static final AttributeKey<String> TYPE_ATTRIBUTE = AttributeKey.valueOf("type");

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, FullHttpRequest request) {
        Map<String, String> params = parseQueryParams(request.uri());
        String type = params.getOrDefault("type", "default");
        ctx.channel().attr(TYPE_ATTRIBUTE).set(type);
        // 继续处理握手
        ctx.fireChannelRead(request.retain());
    }

//    @Override
//    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
//        if (evt instanceof WebSocketServerProtocolHandler.HandshakeComplete) {
//            String type = ctx.channel().attr(TYPE_ATTRIBUTE).get();
//            sessionManager.addSession(type, ctx.channel());
//        }
//        super.userEventTriggered(ctx, evt);
//    }
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.err.println("WebSocket error:");
        cause.printStackTrace();
        ctx.close();
    }
    private Map<String, String> parseQueryParams(String uri) {
        return Arrays.stream(uri.split("\\?"))
                .skip(1)
                .flatMap(query -> Arrays.stream(query.split("&")))
                .map(param -> param.split("="))
                .collect(Collectors.toMap(
                        arr -> arr[0],
                        arr -> arr.length > 1 ? arr[1] : "",
                        (existing, replacement) -> existing
                ));
    }
}