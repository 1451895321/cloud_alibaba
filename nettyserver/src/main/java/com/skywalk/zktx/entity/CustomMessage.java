package com.skywalk.zktx.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomMessage {
    private short magicNumber = 0x55AA; // 魔数
    private int length;      // 数据长度
    private byte[] data;     // 实际数据
    private String content;  // 解码后的内容
}