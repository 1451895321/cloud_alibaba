package com.skywalk.zktx.service.wxlogin;

import com.skywalk.zktx.dto.LoginDto;
import com.skywalk.zktx.dto.RegisterDto;

public interface IAuthService {
    String login(LoginDto loginDto);

    String register(RegisterDto registerDto);

    String logout();

    boolean checkPermission(String username, String url, String method);
}