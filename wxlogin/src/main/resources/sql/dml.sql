-- 用户表
CREATE TABLE `sys_user` (
                            `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
                            `username` varchar(50) NOT NULL COMMENT '用户名',
                            `password` varchar(100) NOT NULL COMMENT '密码',
                            `nick_name` varchar(50) DEFAULT NULL COMMENT '昵称',
                            `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
                            `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
                            `avatar` varchar(255) DEFAULT NULL COMMENT '头像',
                            `sex` tinyint DEFAULT '0' COMMENT '性别(0-未知 1-男 2-女)',
                            `status` tinyint DEFAULT '1' COMMENT '状态(0-禁用 1-正常)',
                            `openid` varchar(64) DEFAULT NULL COMMENT '微信openid',
                            `unionid` varchar(64) DEFAULT NULL COMMENT '微信unionid',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `idx_username` (`username`),
                            UNIQUE KEY `idx_openid` (`openid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';

-- 角色表
CREATE TABLE `sys_role` (
                            `id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
                            `name` varchar(50) NOT NULL COMMENT '角色名称',
                            `code` varchar(50) NOT NULL COMMENT '角色编码',
                            `remark` varchar(255) DEFAULT NULL COMMENT '备注',
                            `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                            `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `idx_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色表';

-- 用户角色关联表
CREATE TABLE `sys_user_role` (
                                 `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
                                 `user_id` bigint NOT NULL COMMENT '用户ID',
                                 `role_id` bigint NOT NULL COMMENT '角色ID',
                                 `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                 PRIMARY KEY (`id`),
                                 UNIQUE KEY `idx_user_role` (`user_id`,`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户角色关联表';

-- 权限表
CREATE TABLE `sys_permission` (
                                  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '权限ID',
                                  `name` varchar(50) NOT NULL COMMENT '权限名称',
                                  `code` varchar(50) NOT NULL COMMENT '权限编码',
                                  `type` tinyint NOT NULL COMMENT '权限类型(1-菜单 2-按钮 3-API)',
                                  `url` varchar(255) DEFAULT NULL COMMENT '权限路径',
                                  `method` varchar(10) DEFAULT NULL COMMENT '请求方法(GET,POST等)',
                                  `parent_id` bigint DEFAULT '0' COMMENT '父权限ID',
                                  `order_num` int DEFAULT '0' COMMENT '排序',
                                  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
                                  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                                  PRIMARY KEY (`id`),
                                  UNIQUE KEY `idx_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='权限表';

-- 角色权限关联表
CREATE TABLE `sys_role_permission` (
                                       `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
                                       `role_id` bigint NOT NULL COMMENT '角色ID',
                                       `permission_id` bigint NOT NULL COMMENT '权限ID',
                                       `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                       PRIMARY KEY (`id`),
                                       UNIQUE KEY `idx_role_permission` (`role_id`,`permission_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色权限关联表';

-- 初始化数据
-- 初始角色
INSERT INTO `sys_role` (`name`, `code`, `remark`) VALUES
                                                      ('管理员', 'ROLE_ADMIN', '系统管理员'),
                                                      ('普通用户', 'ROLE_USER', '普通用户');

-- 初始权限
INSERT INTO `sys_permission` (`name`, `code`, `type`, `url`, `method`, `parent_id`, `order_num`, `remark`) VALUES
                                                                                                               ('用户管理', 'user:manage', 1, '/user', NULL, 0, 1, '用户管理菜单'),
                                                                                                               ('用户列表', 'user:list', 3, '/user/list', 'GET', 1, 1, '获取用户列表'),
                                                                                                               ('用户添加', 'user:add', 3, '/user/add', 'POST', 1, 2, '添加用户'),
                                                                                                               ('用户编辑', 'user:edit', 3, '/user/edit', 'PUT', 1, 3, '编辑用户'),
                                                                                                               ('用户删除', 'user:delete', 3, '/user/delete', 'DELETE', 1, 4, '删除用户');

-- 初始管理员角色权限
INSERT INTO `sys_role_permission` (`role_id`, `permission_id`) VALUES
                                                                   (1, 1), (1, 2), (1, 3), (1, 4), (1, 5);

-- 初始管理员用户
INSERT INTO `sys_user` (`username`, `password`, `nick_name`, `status`) VALUES
    ('admin', '$2a$10$EblZqNptyYvcLm/VwDCVAuBjzZOI7khzdyGPBr08PpIi0na624b8.', '管理员', 1);

-- 初始用户角色
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES (1, 1);