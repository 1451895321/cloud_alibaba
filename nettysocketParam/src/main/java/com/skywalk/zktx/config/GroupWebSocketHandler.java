package com.skywalk.zktx.config;// handler/GroupWebSocketHandler.java
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.util.AttributeKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@ChannelHandler.Sharable
public class GroupWebSocketHandler extends SimpleChannelInboundHandler<WebSocketFrame> {

    private static final AttributeKey<String> GROUP_KEY = AttributeKey.valueOf("type");

    @Autowired
    private WebSocketSessionManager sessionManager;

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof WebSocketServerProtocolHandler.HandshakeComplete) {
            // 从URI中获取group参数
            String uri = ((WebSocketServerProtocolHandler.HandshakeComplete) evt).requestUri();
            String group = extractGroupFromUri(uri);
            
            ctx.channel().attr(GROUP_KEY).set(group);
            sessionManager.addSession(group, ctx.channel());
            System.out.println("WebSocket连接已建立，类型: " + group + ", ChannelId: " + ctx.channel().id());
        }
        super.userEventTriggered(ctx, evt);
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, WebSocketFrame frame) throws Exception {
        if (frame instanceof TextWebSocketFrame textFrame) {
            String message = textFrame.text();
            String group = ctx.channel().attr(GROUP_KEY).get();
            System.out.printf("Received from group [%s]: %s%n", group, message);
            
            // 回显消息
            ctx.writeAndFlush(new TextWebSocketFrame("Echo: " + message));
        }
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        String group = ctx.channel().attr(GROUP_KEY).get();
        if (group != null) {
            sessionManager.removeSession(group, ctx.channel());
            System.out.println("WebSocket连接已断开，类型: " + group + ", ChannelId: " + ctx.channel().id());
        }
        super.channelInactive(ctx);
    }
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        System.err.println("WebSocket通信异常，关闭连接: " + cause.getMessage());
        ctx.close();
    }


    private String extractGroupFromUri(String uri) {
        // 简单解析查询参数
        int queryStart = uri.indexOf('?');
        if (queryStart == -1) return "default";

        String query = uri.substring(queryStart + 1);
        for (String param : query.split("&")) {
            String[] pair = param.split("=");
            if (pair.length == 2 && "type".equals(pair[0])) {
                return pair[1];
            }
        }
        return "default";
    }
}