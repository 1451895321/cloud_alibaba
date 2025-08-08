package com.skywalk.zktx.config;// handler/WebSocketMessageHandler.java
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.util.AttributeKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.CopyOnWriteArraySet;

@Component
@ChannelHandler.Sharable
public class WebSocketMessageHandler extends SimpleChannelInboundHandler<WebSocketFrame> {

    @Autowired
    private WebSocketSessionManager sessionManager;

    private static final AttributeKey<String> TYPE_ATTRIBUTE = AttributeKey.valueOf("type");

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketFrame frame) {
        if (frame instanceof TextWebSocketFrame textFrame) {
            String message = textFrame.text();
            System.out.println("Received from " + ctx.channel().attr(TYPE_ATTRIBUTE).get() +
                             ": " + message);
            ctx.writeAndFlush(new TextWebSocketFrame("Echo: " + message));
        }
    }

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof WebSocketServerProtocolHandler.HandshakeComplete) {
            String type = ctx.channel().attr(TYPE_ATTRIBUTE).get();
            sessionManager.addSession(type, ctx.channel());
        }
        super.userEventTriggered(ctx, evt);
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx)  throws Exception{
        String type = ctx.channel().attr(TYPE_ATTRIBUTE).get();
        sessionManager.removeSession(type, ctx.channel());
        super.channelInactive(ctx);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        cause.printStackTrace();
        ctx.close();
    }
}