package com.skywalk.zktx.entity;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class CustomDecoder extends ByteToMessageDecoder {
    private static final int HEADER_SIZE = 6; // 魔数(2) + 长度(4)
    
    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        // 可读数据不足头部大小，等待下次读取
        if (in.readableBytes() < HEADER_SIZE) {
            return;
        }
        
        in.markReaderIndex(); // 标记当前位置
        
        // 读取魔数
        short magicNumber = in.readShort();
        if (magicNumber != 0x55AA) {
            in.resetReaderIndex(); // 重置读取位置
            throw new RuntimeException("Invalid magic number: " + magicNumber);
        }
        
        // 读取数据长度
        int dataLength = in.readInt();
        
        // 数据未完全到达，等待下次读取
        if (in.readableBytes() < dataLength) {
            in.resetReaderIndex();
            return;
        }
        
        // 读取数据
        byte[] data = new byte[dataLength];
        in.readBytes(data);
        
        // 构建消息对象
        CustomMessage message = new CustomMessage();
        message.setMagicNumber(magicNumber);
        message.setLength(dataLength);
        message.setData(data);
        message.setContent(new String(data, StandardCharsets.UTF_8));
        
        out.add(message);
    }
}