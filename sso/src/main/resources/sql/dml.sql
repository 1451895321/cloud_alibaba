-- 初始化客户端数据
INSERT INTO oauth2_registered_client (
    id,
     client_id,
     client_secret,
    client_name,
    client_authentication_methods,
     authorization_grant_types,
    redirect_uris,
     scopes,
     client_settings,
     token_settings
) VALUES (
             '1',
          'web-client',
          '{bcrypt}$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG',
          'Web Application',
             'client_secret_basic',
          'authorization_code,refresh_token,client_credentials',
             'http://localhost:8081/login/oauth2/code/web-client,http://localhost:8082/login/oauth2/code/web-client',
             'openid,profile,email,read,write',
             '{"@class":"java.util.Collections$UnmodifiableMap","settings.client.require-proof-key":false,"settings.client.require-authorization-consent":true}',
             '{"@class":"java.util.Collections$UnmodifiableMap","settings.token.reuse-refresh-tokens":true,"settings.token.id-token-signature-algorithm":"RS256","settings.token.access-token-time-to-live":300,"settings.token.access-token-format":"self-contained","settings.token.refresh-token-time-to-live":3600,"settings.token.authorization-code-time-to-live":300}'
         );



INSERT INTO oauth2_registered_client
(id,
 client_id,
 client_secret,
 client_name,
 client_authentication_methods,
 authorization_grant_types,
 redirect_uris,
 scopes,
 client_settings,
 token_settings)
VALUES
    ('1',
     'client-app',
     '{bcrypt}$2a$10$NlBC84MVb7F95EXYTXwLneXgCca6/GipyWR5NHm8K0203bSQMLpvm',
     'Client Application',
     'client_secret_basic',
     'authorization_code,refresh_token,client_credentials',
     'http://127.0.0.1:8080/login/oauth2/code/client-app-oidc',
     'openid,profile,message.read,message.write',
     '{"@class":"java.util.Collections$UnmodifiableMap","settings.client.require-proof-key":false,"settings.client.require-authorization-consent":true}',
     '{"@class":"java.util.Collections$UnmodifiableMap","settings.token.reuse-refresh-tokens":true,"settings.token.id-token-signature-algorithm":["org.springframework.security.oauth2.jose.jws.SignatureAlgorithm","RS256"],"settings.token.access-token-time-to-live":["java.time.Duration",300.000000000],"settings.token.access-token-format":{"@class":"org.springframework.security.oauth2.server.authorization.settings.OAuth2TokenFormat","value":"self-contained"},"settings.token.refresh-token-time-to-live":["java.time.Duration",3600.000000000],"settings.token.authorization-code-time-to-live":["java.time.Duration",300.000000000]}');

-- 初始化角色数据
INSERT INTO sys_role (role_name, role_code) VALUES
                                                ('管理员', 'ROLE_ADMIN'),
                                                ('普通用户', 'ROLE_USER');

-- 初始化用户数据 (密码都是123456)
INSERT INTO sys_user (username, password, enabled, account_non_expired, account_non_locked, credentials_non_expired) VALUES
                                                                                                                         ('admin', '{bcrypt}$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 1, 1, 1, 1),
                                                                                                                         ('user1', '{bcrypt}$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 1, 1, 1, 1),
                                                                                                                         ('user2', '{bcrypt}$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 1, 1, 1, 1);

-- 初始化用户角色关联
INSERT INTO sys_user_role (user_id, role_id) VALUES
                                                 (1, 1), (1, 2),  -- admin有管理员和普通用户角色
                                                 (2, 2),          -- user1只有普通用户角色
                                                 (3, 2);          -- user2只有普通用户角色