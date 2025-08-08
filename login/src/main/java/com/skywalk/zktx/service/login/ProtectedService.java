package com.skywalk.zktx.service.login;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ProtectedService {

    @PreAuthorize("hasAuthority('admin:read')")
    public String adminRead() {
        return "Admin read operation";
    }

    @PreAuthorize("hasAuthority('user:write')")
    public String userWrite() {
        return "User write operation";
    }
}
