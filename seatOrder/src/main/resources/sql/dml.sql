CREATE TABLE `t_stock` (
                           `id` bigint NOT NULL AUTO_INCREMENT,
                           `product_id` bigint NOT NULL,
                           `total` int  NULL,
                           `used` int  NULL,
                           `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
                           `update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                           PRIMARY KEY (`id`),
                           UNIQUE KEY `product_id` (`product_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1144225308187537410 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `t_order` (
                           `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                           `order_no` varchar(255) DEFAULT NULL COMMENT '订单编号',
                           `user_id` bigint DEFAULT NULL COMMENT '用户ID',
                           `product_id` bigint DEFAULT NULL COMMENT '商品ID',
                           `count` int DEFAULT NULL COMMENT '购买数量',
                           `amount` decimal(19,2) DEFAULT NULL COMMENT '订单金额',
                           `status` int DEFAULT NULL COMMENT '订单状态:0-创建中,1-已完成',
                           `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                           `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                           PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单表';