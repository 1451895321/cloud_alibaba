package com.skywalk.zktx.controller;

import com.alibaba.fastjson2.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class ClientController {

    private static final Logger log = LoggerFactory.getLogger(ClientController.class);


    @GetMapping("/success")
    public String home(Model model,
                       @RegisteredOAuth2AuthorizedClient OAuth2AuthorizedClient authorizedClient,
                       @AuthenticationPrincipal OAuth2User oauth2User) {

        log.info(JSONObject.toJSONString(oauth2User));

        log.info(JSONObject.toJSONString(authorizedClient));
        model.addAttribute("token", authorizedClient.getAccessToken().getTokenValue());
        model.addAttribute("refreshToken", authorizedClient.getRefreshToken() != null ?
                authorizedClient.getRefreshToken().getTokenValue() : "N/A");


        Map<String, Object> attributes = oauth2User.getAttributes();

        // 将用户信息添加到模型
        model.addAttribute("username", oauth2User.getName());
        model.addAttribute("attributes", attributes);


        return "success";
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }


}