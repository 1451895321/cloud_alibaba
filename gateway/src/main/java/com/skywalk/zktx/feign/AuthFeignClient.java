package com.skywalk.zktx.feign;

import com.skywalk.zktx.entity.ContextUser;
import com.skywalk.zktx.entity.PermissionCheckDTO;
import com.skywalk.zktx.entity.ResponseResult;
import lombok.Data;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "auth-service", path = "/auth")
public interface AuthFeignClient {
    
    @PostMapping("/validateToken")
    ResponseResult<Boolean> validateToken(@RequestHeader("Authorization") String token);
    
    @PostMapping("/checkPermission")
    ResponseResult<Boolean> checkPermission(
            @RequestHeader("Authorization") String token,
            @RequestBody PermissionCheckDTO permissionCheckDTO);


    @PostMapping("/getUserDetails")
     ResponseResult<ContextUser> getUserDetails(
            @RequestHeader("Authorization") String token);
}
