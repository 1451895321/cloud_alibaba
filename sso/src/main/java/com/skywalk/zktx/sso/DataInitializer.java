package com.skywalk.zktx.sso;

import cn.hutool.core.lang.UUID;
import com.skywalk.zktx.domain.SysUser;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {



    @Autowired
    private  RegisteredClientRepository  clientRepository;

    @Autowired
    private  PasswordEncoder passwordEncoder;

    @Autowired
    private JdbcUserDetailsService userDetailsService;

    @Override
    public void run(String... args) {
//        // 初始化客户端
//        dsInit();
//        initMallHelloClient() ;
//        // 初始化用户
//        initUser();
    }

    public void initUser() {
        SysUser admin = new SysUser();
        admin.setUsername("admin");
        admin.setPassword("123456");
        userDetailsService.createUser(admin, List.of("ROLE_ADMIN", "ROLE_USER"));

        SysUser user1 = new SysUser();
        user1.setUsername("user1");
        user1.setPassword("123456");
        userDetailsService.createUser(user1, List.of("ROLE_USER"));
    }

    public void dsInit() {
        String clientId = "client-app";
        RegisteredClient client = clientRepository.findByClientId(clientId);
        String id = client != null ? client.getId() : UUID.randomUUID().toString();

        RegisteredClient oidcClient = RegisteredClient.withId(id)
                .clientId(clientId)
                .clientSecret(passwordEncoder.encode("secret"))
                .clientName(clientId)
                // 需要设置clientSecret过期时间，否则默认非常短回到只token接口401
                .clientSecretExpiresAt(Instant.now().plus(Duration.ofDays(36500)))
                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                .redirectUri("http://127.0.0.1:8081/login/oauth2/code/client-app")
//                .postLogoutRedirectUri("http://127.0.0.1:8081/")
                .scope(OidcScopes.OPENID)
                .scope(OidcScopes.PROFILE)
                .scope(OidcScopes.ADDRESS)
                .scope(OidcScopes.EMAIL)
                .scope(OidcScopes.PHONE)
                .scope("read")
                .scope("write")
                .clientSettings(ClientSettings.builder().requireAuthorizationConsent(true).build())
                .tokenSettings(TokenSettings.builder()
                        .authorizationCodeTimeToLive(Duration.ofMinutes(30)) // 5分钟有效期
                        .accessTokenTimeToLive(Duration.ofHours(1))
                        .refreshTokenTimeToLive(Duration.ofHours(10))
                        .build())
                .build();
        clientRepository.save(oidcClient);
    }

    // 注册测试client
    private void initMallHelloClient() {

        String clientId = "hello";
        String clientSecret = "123456";
        String clientName = "Hello客户端";

        String encodeSecret = passwordEncoder.encode(clientSecret);

        RegisteredClient client = clientRepository.findByClientId(clientId);
        String id = client != null ? client.getId() : UUID.randomUUID().toString();

        RegisteredClient registeredClient = RegisteredClient.withId(id)
                .clientId(clientId)
                .clientSecret(encodeSecret)
                .clientName(clientName)
                // 需要设置clientSecret过期时间，否则默认非常短回到只token接口401
                .clientSecretExpiresAt(Instant.now().plus(Duration.ofDays(36500)))
                .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)
                .authorizationGrantType(AuthorizationGrantType.PASSWORD)
                // 密码模式
                .redirectUri("http://127.0.0.1:8080/authorized")
                .postLogoutRedirectUri("http://127.0.0.1:8080/logged-out")
                .scope(OidcScopes.OPENID)
                .scope(OidcScopes.PROFILE)
                .scope("email")
                .scope("read")
                .scope("write")
                .tokenSettings(TokenSettings.builder().refreshTokenTimeToLive(Duration.ofDays(30)).accessTokenTimeToLive(Duration.ofDays(1)).build())
                .clientSettings(ClientSettings.builder().requireAuthorizationConsent(true).build())
                .build();
        clientRepository.save(registeredClient);
    }

}