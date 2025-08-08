-- 订单库1
CREATE DATABASE order_db_0;
USE order_db_0;

-- 订单表0
CREATE TABLE t_order_0 (
                           order_id BIGINT PRIMARY KEY COMMENT '订单ID，雪花算法生成',
                           user_id BIGINT NOT NULL COMMENT '用户ID',
                           order_amount DECIMAL(18,2) NOT NULL COMMENT '订单金额',
                           order_status TINYINT NOT NULL COMMENT '订单状态',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_user_id (user_id)
) COMMENT '订单表0';

-- 订单表1
CREATE TABLE t_order_1 (
                           order_id BIGINT PRIMARY KEY COMMENT '订单ID，雪花算法生成',
                           user_id BIGINT NOT NULL COMMENT '用户ID',
                           order_amount DECIMAL(18,2) NOT NULL COMMENT '订单金额',
                           order_status TINYINT NOT NULL COMMENT '订单状态',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_user_id (user_id)
) COMMENT '订单表1';

-- 订单库2
CREATE DATABASE order_db_1;
USE order_db_1;

-- 订单表0
CREATE TABLE t_order_0 (
                           order_id BIGINT PRIMARY KEY COMMENT '订单ID，雪花算法生成',
                           user_id BIGINT NOT NULL COMMENT '用户ID',
                           order_amount DECIMAL(18,2) NOT NULL COMMENT '订单金额',
                           order_status TINYINT NOT NULL COMMENT '订单状态',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_user_id (user_id)
) COMMENT '订单表0';

-- 订单表1
CREATE TABLE t_order_1 (
                           order_id BIGINT PRIMARY KEY COMMENT '订单ID，雪花算法生成',
                           user_id BIGINT NOT NULL COMMENT '用户ID',
                           order_amount DECIMAL(18,2) NOT NULL COMMENT '订单金额',
                           order_status TINYINT NOT NULL COMMENT '订单状态',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_user_id (user_id)
) COMMENT '订单表1';