package com.skywalk.zktx.controller;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.bean.WxMaUserInfo;
import com.alibaba.fastjson2.JSONObject;
import com.skywalk.zktx.entity.WechatLoginDTO;
import com.skywalk.zktx.entity.WxUserInfo;
import com.skywalk.zktx.handle.ContextHandle;
import com.skywalk.zktx.service.wxlogin.IWxAuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 192.168.9.32
@Slf4j
@RestController
@RequestMapping("/auth/wx")
public class WxAuthController {
    
    @Autowired
    private IWxAuthService wxAuthService;

    @Autowired
    private WxMaService wxMaService;
    
    @PostMapping("/login")
    public String wxLogin(@RequestBody WechatLoginDTO wxLoginDto) {
        return wxAuthService.wxLogin(wxLoginDto);
    }

    @PostMapping("/userinfo")
    public ResponseEntity<?> saveUserInfo(
            @RequestBody WxUserInfo userInfo,
            @RequestHeader("Authorization") String token
    ) {

        System.out.println(JSONObject.toJSONString(userInfo));
        log.info(token);

        // 3. 返回成功
        return ResponseEntity.ok("用户信息保存成功");
    }

}