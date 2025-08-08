-- 用户表
CREATE TABLE `sys_user` (
                            `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                            `username` varchar(50) NOT NULL COMMENT '用户名',
                            `password` varchar(100) NOT NULL COMMENT '密码',
                            `nick_name` varchar(50) DEFAULT NULL COMMENT '昵称',
                            `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
                            `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
                            `avatar` varchar(255) DEFAULT NULL COMMENT '头像',
                            `status` tinyint DEFAULT '1' COMMENT '状态（0-禁用，1-正常）',
                            `wx_openid` varchar(100) DEFAULT NULL COMMENT '微信openid',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `idx_username` (`username`),
                            UNIQUE KEY `idx_wx_openid` (`wx_openid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='系统用户表';

-- 角色表
CREATE TABLE `sys_role` (
                            `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                            `code` varchar(50) NOT NULL COMMENT '角色编码',
                            `name` varchar(50) NOT NULL COMMENT '角色名称',
                            `description` varchar(255) DEFAULT NULL COMMENT '角色描述',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `idx_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色表';

-- 用户角色关联表
CREATE TABLE `sys_user_role` (
                                 `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                 `user_id` bigint NOT NULL COMMENT '用户ID',
                                 `role_id` bigint NOT NULL COMMENT '角色ID',
                                 `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `idx_user_role` (`user_id`,`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户角色关联表';

-- 权限表
CREATE TABLE `sys_permission` (
                                  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                  `parent_id` bigint DEFAULT NULL COMMENT '父权限ID',
                                  `code` varchar(50) NOT NULL COMMENT '权限编码',
                                  `name` varchar(50) NOT NULL COMMENT '权限名称',
                                  `type` tinyint NOT NULL COMMENT '权限类型（1-菜单，2-按钮，3-API）',
                                  `path` varchar(255) DEFAULT NULL COMMENT '路径',
                                  `component` varchar(255) DEFAULT NULL COMMENT '组件',
                                  `icon` varchar(100) DEFAULT NULL COMMENT '图标',
                                  `sort` int DEFAULT '0' COMMENT '排序',
                                  `status` tinyint DEFAULT '1' COMMENT '状态（0-禁用，1-正常）',
                                  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                  PRIMARY KEY (`id`),
                                  UNIQUE KEY `idx_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='权限表';

-- 角色权限关联表
CREATE TABLE `sys_role_permission` (
                                       `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                                       `role_id` bigint NOT NULL COMMENT '角色ID',
                                       `permission_id` bigint NOT NULL COMMENT '权限ID',
                                       `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                       PRIMARY KEY (`id`),
                                       UNIQUE KEY `idx_role_permission` (`role_id`,`permission_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色权限关联表';

-- API权限表（用于动态URL权限控制）
CREATE TABLE `sys_api` (
                           `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                           `url` varchar(255) NOT NULL COMMENT 'API URL',
                           `method` varchar(10) NOT NULL COMMENT '请求方法',
                           `permission_code` varchar(50) DEFAULT NULL COMMENT '所需权限编码',
                           `description` varchar(255) DEFAULT NULL COMMENT '描述',
                           `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                           `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                           PRIMARY KEY (`id`),
                           UNIQUE KEY `idx_url_method` (`url`,`method`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='API权限表';

-- 初始化数据
-- 初始角色
INSERT INTO `sys_role` (`code`, `name`, `description`) VALUES
                                                           ('ROLE_ADMIN', '管理员', '系统管理员'),
                                                           ('ROLE_USER', '普通用户', '普通用户');

-- 初始权限
INSERT INTO `sys_permission` (`parent_id`, `code`, `name`, `type`, `path`, `component`, `icon`, `sort`) VALUES
                                                                                                            (NULL, 'system:user:list', '用户列表', 1, '/system/user', 'system/user/index', 'user', 1),
                                                                                                            (NULL, 'system:role:list', '角色列表', 1, '/system/role', 'system/role/index', 'role', 2),
                                                                                                            (NULL, 'system:permission:list', '权限列表', 1, '/system/permission', 'system/permission/index', 'permission', 3),
                                                                                                            (1, 'system:user:add', '用户新增', 2, NULL, NULL, NULL, 1),
                                                                                                            (1, 'system:user:edit', '用户编辑', 2, NULL, NULL, NULL, 2),
                                                                                                            (1, 'system:user:delete', '用户删除', 2, NULL, NULL, NULL, 3);

-- 初始API权限
INSERT INTO `sys_api` (`url`, `method`, `permission_code`, `description`) VALUES
                                                                              ('/api/v1/users', 'GET', 'system:user:list', '获取用户列表'),
                                                                              ('/api/v1/users', 'POST', 'system:user:add', '新增用户'),
                                                                              ('/api/v1/users/**', 'PUT', 'system:user:edit', '编辑用户'),
                                                                              ('/api/v1/users/**', 'DELETE', 'system:user:delete', '删除用户'),
                                                                              ('/api/v1/roles', 'GET', 'system:role:list', '获取角色列表'),
                                                                              ('/api/v1/permissions', 'GET', 'system:permission:list', '获取权限列表');

-- 初始管理员用户
INSERT INTO `sys_user` (`username`, `password`, `nick_name`, `phone`, `email`, `status`) VALUES
    ('admin', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8QuOh0Db2ly.', '管理员', '13800138000', 'admin@example.com', 1);

-- 初始用户角色关联
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES
    (1, 1);

-- 初始角色权限关联
INSERT INTO `sys_role_permission` (`role_id`, `permission_id`) VALUES
                                                                   (1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6);