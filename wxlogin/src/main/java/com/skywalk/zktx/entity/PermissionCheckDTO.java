package com.skywalk.zktx.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public  class PermissionCheckDTO implements Serializable {
    private String url;
    private String method;
}