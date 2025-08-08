-- 创建数据库
CREATE DATABASE IF NOT EXISTS oauth2_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE oauth2_system;

-- 客户端表
CREATE TABLE IF NOT EXISTS oauth2_registered_client (
                                                        id varchar(100) NOT NULL,
    client_id varchar(100) NOT NULL,
    client_id_issued_at timestamp DEFAULT CURRENT_TIMESTAMP NOT NULL,
    client_secret varchar(200) DEFAULT NULL,
    client_secret_expires_at timestamp DEFAULT NULL,
    client_name varchar(200) NOT NULL,
    client_authentication_methods varchar(1000) NOT NULL,
    authorization_grant_types varchar(1000) NOT NULL,
    redirect_uris varchar(1000) DEFAULT NULL,
    scopes varchar(1000) NOT NULL,
    client_settings varchar(2000) NOT NULL,
    token_settings varchar(2000) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY (client_id)
    );

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
                                        id bigint NOT NULL AUTO_INCREMENT,
                                        username varchar(50) NOT NULL,
    password varchar(100) NOT NULL,
    enabled tinyint(1) NOT NULL DEFAULT 1,
    account_non_expired tinyint(1) NOT NULL DEFAULT 1,
    account_non_locked tinyint(1) NOT NULL DEFAULT 1,
    credentials_non_expired tinyint(1) NOT NULL DEFAULT 1,
    PRIMARY KEY (id),
    UNIQUE KEY (username)
    );

-- 角色表
CREATE TABLE IF NOT EXISTS sys_role (
                                        id bigint NOT NULL AUTO_INCREMENT,
                                        role_name varchar(50) NOT NULL,
    role_code varchar(50) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY (role_code)
    );

-- 用户角色关联表
CREATE TABLE IF NOT EXISTS sys_user_role (
                                             id bigint NOT NULL AUTO_INCREMENT,
                                             user_id bigint NOT NULL,
                                             role_id bigint NOT NULL,
                                             PRIMARY KEY (id)
    );