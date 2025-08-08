package com.skywalk.zktx.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * @author:lwf
 * @description：信息发布控制类
 * @company:Skywalk
 * @version:1.0
 * @date:2025/5/9 15:17
 */
@Data
public class RegisterDto implements Serializable {


    /**
     *
     */
    @TableField(value = "username")
    private String username;

    /**
     *
     */
    @TableField(value = "password")
    private String password;
}
