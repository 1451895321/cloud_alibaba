package com.skywalk.zktx.entity;

import com.skywalk.zktx.domain.SysPermission;
import com.skywalk.zktx.domain.SysUser;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class ContextUser  {

    private String username;
    private String authoritiesHeader;


}