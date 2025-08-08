-- 库存库1
CREATE DATABASE stock_db_0;
USE stock_db_0;

-- 商品库存表0
CREATE TABLE t_stock_0 (
                           stock_id BIGINT PRIMARY KEY COMMENT '库存ID，雪花算法生成',
                           product_id BIGINT NOT NULL COMMENT '商品ID',
                           stock_count INT NOT NULL COMMENT '库存数量',
                           frozen_count INT NOT NULL DEFAULT 0 COMMENT '冻结库存',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_product_id (product_id)
) COMMENT '商品库存表0';

-- 商品库存表1
CREATE TABLE t_stock_1 (
                           stock_id BIGINT PRIMARY KEY COMMENT '库存ID，雪花算法生成',
                           product_id BIGINT NOT NULL COMMENT '商品ID',
                           stock_count INT NOT NULL COMMENT '库存数量',
                           frozen_count INT NOT NULL DEFAULT 0 COMMENT '冻结库存',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_product_id (product_id)
) COMMENT '商品库存表1';

-- 库存库2
CREATE DATABASE stock_db_1;
USE stock_db_1;

-- 商品库存表0
CREATE TABLE t_stock_0 (
                           stock_id BIGINT PRIMARY KEY COMMENT '库存ID，雪花算法生成',
                           product_id BIGINT NOT NULL COMMENT '商品ID',
                           stock_count INT NOT NULL COMMENT '库存数量',
                           frozen_count INT NOT NULL DEFAULT 0 COMMENT '冻结库存',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_product_id (product_id)
) COMMENT '商品库存表0';

-- 商品库存表1
CREATE TABLE t_stock_1 (
                           stock_id BIGINT PRIMARY KEY COMMENT '库存ID，雪花算法生成',
                           product_id BIGINT NOT NULL COMMENT '商品ID',
                           stock_count INT NOT NULL COMMENT '库存数量',
                           frozen_count INT NOT NULL DEFAULT 0 COMMENT '冻结库存',
                           create_time DATETIME NOT NULL COMMENT '创建时间',
                           update_time DATETIME NOT NULL COMMENT '更新时间',
                           INDEX idx_product_id (product_id)
) COMMENT '商品库存表1';