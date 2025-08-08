-- 用户表
CREATE TABLE sys_user (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          username VARCHAR(50) NOT NULL UNIQUE,
                          password VARCHAR(255) NOT NULL,
                          enabled BOOLEAN DEFAULT TRUE
);

-- 角色表
CREATE TABLE sys_role (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          role_name VARCHAR(50) NOT NULL UNIQUE
);

-- 用户 - 角色关联表
CREATE TABLE sys_user_role (
                               user_id BIGINT,
                               role_id BIGINT,
                               FOREIGN KEY (user_id) REFERENCES sys_user(id),
                               FOREIGN KEY (role_id) REFERENCES sys_role(id),
                               PRIMARY KEY (user_id, role_id)
);

-- 权限表
CREATE TABLE sys_permission (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                permission_name VARCHAR(50) NOT NULL UNIQUE,
                                url VARCHAR(255)
);

-- 角色 - 权限关联表
CREATE TABLE sys_role_permission (
                                     role_id BIGINT,
                                     permission_id BIGINT,
                                     FOREIGN KEY (role_id) REFERENCES sys_role(id),
                                     FOREIGN KEY (permission_id) REFERENCES sys_permission(id),
                                     PRIMARY KEY (role_id, permission_id)
);

-- 插入角色
INSERT INTO sys_role (role_name) VALUES ('ROLE_ADMIN'), ('ROLE_USER');

-- 插入权限
INSERT INTO sys_permission (permission_name, url) VALUES
                                                      ('user:read', '/api/user/read'),
                                                      ('user:write', '/api/user/write'),
                                                      ('admin:read', '/api/admin/read'),
                                                      ('admin:write', '/api/admin/write');

-- 关联角色和权限
INSERT INTO sys_role_permission (role_id, permission_id) VALUES
                                                             (1, 3), (1, 4),  -- 管理员角色拥有 admin:read 和 admin:write 权限
                                                             (2, 1), (2, 2);  -- 用户角色拥有 user:read 和 user:write 权限