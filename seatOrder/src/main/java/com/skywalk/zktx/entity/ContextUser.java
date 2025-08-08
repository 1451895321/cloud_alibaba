package com.skywalk.zktx.entity;

import lombok.Data;

@Data
public class ContextUser {

    private String username;
    private String authoritiesHeader;


}