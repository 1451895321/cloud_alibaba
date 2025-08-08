package com.skywalk.zktx.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * @author:lwf
 * @description：信息发布控制类
 * @company:Skywalk
 * @version:1.0
 * @date:2025/6/12 11:35
 */
@Data
public class LoginDto implements Serializable {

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
