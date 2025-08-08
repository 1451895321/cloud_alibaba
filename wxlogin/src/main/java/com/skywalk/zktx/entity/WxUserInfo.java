package com.skywalk.zktx.entity;

import lombok.Data;

@Data
public class WxUserInfo {
    private String openid;
    private String unionid;
    private String nickName;
    private String avatarUrl;
    private Integer gender;
    private String city;
    private String province;
    private String country;
}