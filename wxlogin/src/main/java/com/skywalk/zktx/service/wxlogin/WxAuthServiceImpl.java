package com.skywalk.zktx.service.wxlogin;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.bean.WxMaJscode2SessionResult;
import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.domain.SysRole;
import com.skywalk.zktx.domain.SysUser;
import com.skywalk.zktx.domain.SysUserRole;
import com.skywalk.zktx.entity.LoginUser;
import com.skywalk.zktx.entity.WechatLoginDTO;
import com.skywalk.zktx.entity.WxUserInfo;
import com.skywalk.zktx.handle.ContextHandle;
import com.skywalk.zktx.mapper.SysPermissionMapper;
import com.skywalk.zktx.mapper.SysRoleMapper;
import com.skywalk.zktx.mapper.SysUserMapper;
import com.skywalk.zktx.mapper.SysUserRoleMapper;
import com.skywalk.zktx.util.JwtUtils;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import me.chanjar.weixin.common.error.WxErrorException;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WxAuthServiceImpl implements IWxAuthService {

    @Autowired
    private WxMaService wxMaService;
    
    @Autowired
    private SysUserMapper userMapper;
    
//    @Autowired
//    private RedisCache redisCache;
@Autowired
private SysRoleMapper roleMapper;

    @Autowired
    private JwtUtils jwtUtils;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Autowired
    private SysPermissionMapper permissionMapper;
    
    @Override
    public String wxLogin(WechatLoginDTO wxLoginDto) {
        // 校验code
        String code = wxLoginDto.getCode();
        if (StringUtils.isEmpty(code)) {
            return "code不能为空";
        }
        
        try {
//            String openid = wechatService.getOpenId(wechatLoginDTO.getCode());
            // 获取微信openid
            WxMaJscode2SessionResult session = wxMaService.getUserService().getSessionInfo(code);
            String openid = session.getOpenid();
            System.out.println(openid);
            String unionid = session.getUnionid();
            String sessionKey = session.getSessionKey();
            System.out.println(sessionKey);
            ContextHandle.CONCURRENT_MAP.put(openid,sessionKey);
            // 查询用户是否存在
            SysUser user = userMapper.selectByOpenid(openid);
            if (user == null) {
                // 注册用户
                WxUserInfo wxUserInfo = new WxUserInfo();
                wxUserInfo.setOpenid(openid);
                return wxRegister(wxUserInfo);
            }
            // 用户存在，生成token
            List<SysPermission> permissions = permissionMapper.selectPermissionsByUserId(user.getId());
            LoginUser loginUser = new LoginUser(user, permissions);
            String token = jwtUtils.generateToken(user.getUsername());
            
            // 存入redis
//            String redisKey = "login:" + user.getUsername();
//            redisCache.setCacheObject(redisKey, loginUser, jwtUtils.getExpiration(), TimeUnit.SECONDS);
            
            // 返回token
            Map<String, String> map = new HashMap<>();
            map.put("token", jwtUtils.getTokenPrefix() + token);
            System.out.println(jwtUtils.getTokenPrefix() + token);
            return jwtUtils.getTokenPrefix() + token;
        } catch (WxErrorException e) {
            e.printStackTrace();
        }
        return "失败";
    }
    
    @Override
    public String wxRegister(WxUserInfo wxUserInfo) {
        // 检查openid是否已存在
        if (userMapper.selectByOpenid(wxUserInfo.getOpenid()) != null) {
            return "用户已注册";
        }
        
        // 创建用户
        SysUser user = new SysUser();
        user.setOpenid(wxUserInfo.getOpenid());
        user.setUnionid(wxUserInfo.getUnionid());
        user.setNickName(wxUserInfo.getNickName());
        user.setAvatar(wxUserInfo.getAvatarUrl());
        user.setSex(wxUserInfo.getGender());
        // 生成随机用户名和密码
        user.setUsername("wx_" + RandomStringUtils.randomAlphanumeric(8));
        user.setPassword(passwordEncoder.encode(RandomStringUtils.randomAlphanumeric(16)));
        user.setStatus(1);
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        
        userMapper.insert(user);
        
        // 分配默认角色
        SysRole role = roleMapper.selectByCode("ROLE_USER");
        if (role != null) {
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(role.getId());
            userRole.setCreateTime(new Date());
            userRoleMapper.insert(userRole);
        }
        
        // 生成token
        List<SysPermission> permissions = permissionMapper.selectPermissionsByUserId(user.getId());
        LoginUser loginUser = new LoginUser(user, permissions);
        String token = jwtUtils.generateToken(user.getUsername());
        
        // 存入redis
//        String redisKey = "login:" + user.getUsername();
//        redisCache.setCacheObject(redisKey, loginUser, jwtUtils.getExpiration(), TimeUnit.SECONDS);
        
        // 返回token
        Map<String, String> map = new HashMap<>();
        map.put("token", jwtUtils.getTokenPrefix() + token);
        System.out.println(jwtUtils.getTokenPrefix() + token);
        return jwtUtils.getTokenPrefix() + token;
    }


    public static void main(String[] args) {
        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS512);

// 转换为 Base64 字符串存储（可选）
        String base64Key = java.util.Base64.getEncoder().encodeToString(key.getEncoded());
        System.out.println("安全密钥: " + base64Key);
    }
}