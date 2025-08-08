package com.skywalk.zktx.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一API响应结果封装
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseResult<T> {
    private Integer code;     // 状态码
    private String message;   // 返回消息
    private T data;           // 返回数据
    
    // 成功响应（带数据）
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(200, "操作成功", data);
    }
    
    // 成功响应（不带数据）
    public static <T> ResponseResult<T> success() {
        return new ResponseResult<>(200, "操作成功", null);
    }
    
    // 失败响应（自定义错误信息）
    public static <T> ResponseResult<T> fail(String message) {
        return new ResponseResult<>(500, message, null);
    }
    
    // 失败响应（自定义状态码和错误信息）
    public static <T> ResponseResult<T> fail(Integer code, String message) {
        return new ResponseResult<>(code, message, null);
    }
    
    // 判断响应是否成功
    public boolean isSuccess() {
        return this.code != null && this.code == 200;
    }
    
    // 判断响应是否失败
    public boolean isFail() {
        return !isSuccess();
    }
    
    // 链式设置方法
    public ResponseResult<T> code(Integer code) {
        this.code = code;
        return this;
    }
    
    public ResponseResult<T> message(String message) {
        this.message = message;
        return this;
    }
    
    public ResponseResult<T> data(T data) {
        this.data = data;
        return this;
    }
}