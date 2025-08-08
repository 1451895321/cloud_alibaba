package com.skywalk.zktx.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * 
 * @TableName sys_user
 */
@TableName(value ="sys_user")
@Data
public class SysUser implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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

    /**
     * 
     */
    @TableField(value = "enabled")
    private Boolean enabled;

    /**
     * 
     */
    @TableField(value = "account_non_expired")
    private Boolean accountNonExpired;

    /**
     * 
     */
    @TableField(value = "account_non_locked")
    private Boolean accountNonLocked;

    /**
     * 
     */
    @TableField(value = "credentials_non_expired")
    private Boolean credentialsNonExpired;

    @TableField(exist = false)
    private List<SysRole> roles;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}