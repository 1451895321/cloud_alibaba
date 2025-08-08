package com.skywalk.zktx.entity;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

import java.nio.charset.StandardCharsets;

public class CustomEncoder extends MessageToByteEncoder<CustomMessage> {
    @Override
    protected void encode(ChannelHandlerContext ctx, CustomMessage msg, ByteBuf out) throws Exception {
        // 写入魔数
        out.writeShort(msg.getMagicNumber());
        
        // 写入数据长度
        byte[] data = msg.getContent().getBytes(StandardCharsets.UTF_8);
        out.writeInt(data.length);
        
        // 写入数据
        out.writeBytes(data);
    }
}