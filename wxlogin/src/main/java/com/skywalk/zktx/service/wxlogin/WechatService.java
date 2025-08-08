package com.skywalk.zktx.service.wxlogin;

import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Slf4j
@Service
public class WechatService {
    @Value("${wechat.app-id}")
    private String appId;

    @Value("${wechat.app-secret}")
    private String appSecret;

    private final RestTemplate restTemplate = new RestTemplate();

    // 获取微信OpenID
    public String getOpenId(String code) {
        String url = "https://api.weixin.qq.com/sns/jscode2session";
        String params = "appid=" + appId + "&secret=" + appSecret + "&js_code=" + code + "&grant_type=authorization_code";

        String response = restTemplate.getForObject(url + "?" + params, String.class);

        try {
            JSONObject jsonObject = JSONObject.parseObject(response);
            if (jsonObject.containsKey("openid")) {
                return jsonObject.getString("openid");
            } else {
                log.error("获取微信OpenID失败: {}", response);
                return null;
            }
        } catch (Exception e) {
            log.error("解析微信返回数据失败", e);
            return null;
        }
    }
}