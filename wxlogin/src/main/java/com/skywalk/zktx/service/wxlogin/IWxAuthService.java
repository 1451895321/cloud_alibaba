package com.skywalk.zktx.service.wxlogin;

import com.skywalk.zktx.entity.WechatLoginDTO;
import com.skywalk.zktx.entity.WxUserInfo;

public interface IWxAuthService {
    String wxLogin(WechatLoginDTO wxLoginDto);

    String wxRegister(WxUserInfo wxUserInfo);
}