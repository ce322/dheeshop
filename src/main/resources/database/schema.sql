-- ====================================================
-- 数据库初始化脚本
-- 项目：商城管理系统
-- 作者：yuntian
-- 创建时间：2025-06-27
-- 描述：创建所有必要的数据库表、索引、约束和初始数据
-- ====================================================

-- 设置字符集和校对规则
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ====================================================
-- 1. 创建数据库（可选，如果需要创建新数据库）
-- ====================================================
-- CREATE DATABASE IF NOT EXISTS `yuntian_mall` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
-- USE `yuntian_mall`;

-- ====================================================
-- 2. 删除已存在的表（按依赖关系倒序删除）
-- ====================================================
DROP TABLE IF EXISTS `order_detail`;
DROP TABLE IF EXISTS `cart`;
DROP TABLE IF EXISTS `order`;
DROP TABLE IF EXISTS `address`;
DROP TABLE IF EXISTS `note`;
DROP TABLE IF EXISTS `product`;
DROP TABLE IF EXISTS `categories`;
DROP TABLE IF EXISTS `user`;
DROP TABLE IF EXISTS `admin`;

-- ====================================================
-- 3. 创建管理员表
-- ====================================================
CREATE TABLE `admin` (
                         `admin_id` bigint NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
                         `admin_name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '管理员用户名',
                         `admin_pass` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '管理员密码（MD5加密）',
                         `gender` varchar(10) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
                         `admin_phone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
                         `admin_email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
                         `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                         `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                         `role` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT 'NORMAL' COMMENT '角色：SUPER-超级管理员，NORMAL-普通管理员',
                         PRIMARY KEY (`admin_id`),
                         UNIQUE KEY `uk_admin_name` (`admin_name`),
                         INDEX `idx_admin_role` (`role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员表';

-- ====================================================
-- 4. 创建用户表
-- ====================================================
CREATE TABLE `user` (
                        `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
                        `username` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
                        `userpass` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
                        `gender` varchar(10) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
                        `phone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
                        `user_email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
                        `register_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
                        `level` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT '普通' COMMENT '用户等级',
                        `user_status` int DEFAULT 1 COMMENT '用户状态：0-禁用，1-启用',
                        PRIMARY KEY (`user_id`),
                        UNIQUE KEY `uk_username` (`username`),
                        INDEX `idx_user_status` (`user_status`),
                        INDEX `idx_user_level` (`level`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- ====================================================
-- 5. 创建商品分类表
-- ====================================================
CREATE TABLE `categories` (
                              `category_id` int NOT NULL AUTO_INCREMENT COMMENT '分类ID',
                              `category_name` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分类名称',
                              `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                              `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                              PRIMARY KEY (`category_id`),
                              UNIQUE KEY `uk_category_name` (`category_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品分类表';

-- ====================================================
-- 6. 创建商品表
-- ====================================================
CREATE TABLE `product` (
                           `product_id` int NOT NULL AUTO_INCREMENT COMMENT '商品ID',
                           `product_name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '商品名称',
                           `category_id` int NOT NULL COMMENT '分类ID',
                           `model` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
                           `color` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '颜色',
                           `price` decimal(10,2) NOT NULL COMMENT '价格',
                           `quantity` int DEFAULT 0 COMMENT '库存数量',
                           `image` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品图片URL',
                           `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                           `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                           `product_status` int DEFAULT 1 COMMENT '商品状态：0-下架，1-上架',
                           `sales` int DEFAULT 0 COMMENT '销量',
                           PRIMARY KEY (`product_id`),
                           INDEX `idx_category_id` (`category_id`),
                           INDEX `idx_product_status` (`product_status`),
                           INDEX `idx_price` (`price`),
                           INDEX `idx_sales` (`sales`),
                           CONSTRAINT `fk_product_category` FOREIGN KEY (`category_id`) REFERENCES `categories` (`category_id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品表';

-- ====================================================
-- 7. 创建收货地址表
-- ====================================================
CREATE TABLE `address` (
                           `address_id` int NOT NULL AUTO_INCREMENT COMMENT '地址ID',
                           `address` varchar(500) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '详细地址',
                           `user_id` bigint NOT NULL COMMENT '用户ID',
                           `receiver_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '收货人姓名',
                           `receiver_phone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '收货人电话',
                           `is_default` tinyint DEFAULT 0 COMMENT '是否默认地址：0-否，1-是',
                           `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                           PRIMARY KEY (`address_id`),
                           INDEX `idx_user_id` (`user_id`),
                           INDEX `idx_is_default` (`is_default`),
                           CONSTRAINT `fk_address_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收货地址表';

-- ====================================================
-- 8. 创建订单表
-- ====================================================
CREATE TABLE `order` (
                         `order_id` int NOT NULL AUTO_INCREMENT COMMENT '订单ID',
                         `user_id` bigint NOT NULL COMMENT '用户ID',
                         `order_detail` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '订单备注',
                         `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                         `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                         `total_amount` decimal(10,2) NOT NULL COMMENT '订单总金额',
                         `address_id` int DEFAULT NULL COMMENT '收货地址ID',
                         `status` int DEFAULT 0 COMMENT '订单状态：0-未确认，1-已确认，2-已付款，3-已发货，4-已取消，5-已完成',
                         PRIMARY KEY (`order_id`),
                         INDEX `idx_user_id` (`user_id`),
                         INDEX `idx_status` (`status`),
                         INDEX `idx_create_time` (`create_time`),
                         CONSTRAINT `fk_order_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
                         CONSTRAINT `fk_order_address` FOREIGN KEY (`address_id`) REFERENCES `address` (`address_id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单表';

-- ====================================================
-- 9. 创建订单详情表
-- ====================================================
CREATE TABLE `order_detail` (
                                `order_detail_id` int NOT NULL AUTO_INCREMENT COMMENT '订单详情ID',
                                `order_id` int NOT NULL COMMENT '订单ID',
                                `product_id` int NOT NULL COMMENT '商品ID',
                                `quantity` int NOT NULL DEFAULT 1 COMMENT '购买数量',
                                `price` decimal(10,2) NOT NULL COMMENT '商品单价',
                                `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                PRIMARY KEY (`order_detail_id`),
                                INDEX `idx_order_id` (`order_id`),
                                INDEX `idx_product_id` (`product_id`),
                                CONSTRAINT `fk_order_detail_order` FOREIGN KEY (`order_id`) REFERENCES `order` (`order_id`) ON DELETE CASCADE ON UPDATE RESTRICT,
                                CONSTRAINT `fk_order_detail_product` FOREIGN KEY (`product_id`) REFERENCES `product` (`product_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单详情表';

-- ====================================================
-- 10. 创建购物车表
-- ====================================================
CREATE TABLE `cart` (
                        `cart_id` int NOT NULL AUTO_INCREMENT COMMENT '购物车ID',
                        `user_id` bigint NOT NULL COMMENT '用户ID',
                        `product_id` int NOT NULL COMMENT '商品ID',
                        `quantity` int NOT NULL DEFAULT 1 COMMENT '商品数量',
                        `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        PRIMARY KEY (`cart_id`),
                        UNIQUE KEY `uk_user_product` (`user_id`, `product_id`),
                        INDEX `idx_user_id` (`user_id`),
                        INDEX `idx_product_id` (`product_id`),
                        CONSTRAINT `fk_cart_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT,
                        CONSTRAINT `fk_cart_product` FOREIGN KEY (`product_id`) REFERENCES `product` (`product_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='购物车表';

-- ====================================================
-- 11. 创建笔记表
-- ====================================================
CREATE TABLE `note` (
                        `note_id` int NOT NULL AUTO_INCREMENT COMMENT '笔记ID',
                        `user_id` bigint NOT NULL COMMENT '用户ID',
                        `note_title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '笔记标题',
                        `note_detail` text COLLATE utf8mb4_unicode_ci COMMENT '笔记内容',
                        `note_create` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `note_update` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                        PRIMARY KEY (`note_id`),
                        INDEX `idx_user_id` (`user_id`),
                        INDEX `idx_create_time` (`note_create`),
                        CONSTRAINT `fk_note_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户笔记表';

-- ====================================================
-- 12. 插入初始数据
-- ====================================================

-- 插入管理员数据（密码为123456的MD5值：e10adc3949ba59abbe56e057f20f883e）
INSERT INTO `admin` (`admin_name`, `admin_pass`, `gender`, `admin_phone`, `admin_email`, `role`) VALUES
                                                                                                     ('admin', 'e10adc3949ba59abbe56e057f20f883e', '男', '13800000000', 'admin@example.com', 'SUPER'),
                                                                                                     ('manager', 'e10adc3949ba59abbe56e057f20f883e', '女', '13800000001', 'manager@example.com', 'NORMAL');

-- 插入商品分类数据
INSERT INTO `categories` (`category_name`) VALUES
                                               ('电子产品'),
                                               ('服装鞋帽'),
                                               ('家居用品'),
                                               ('图书音像'),
                                               ('食品饮料'),
                                               ('运动户外'),
                                               ('美妆护肤'),
                                               ('母婴用品');

-- 插入示例用户数据
INSERT INTO `user` (`username`, `userpass`, `gender`, `phone`, `user_email`, `level`, `user_status`) VALUES
                                                                                                         ('testuser', '123456', '男', '13900000000', 'test@example.com', '白银', 1),
                                                                                                         ('demo', '123456', '女', '13900000001', 'demo@example.com', '黄金', 1);

-- 插入示例商品数据
INSERT INTO `product` (`product_name`, `category_id`, `model`, `color`, `price`, `quantity`, `product_status`, `sales`) VALUES
                                                                                                                            ('iPhone 15 Pro', 1, '256GB', '深空灰', 8999.00, 50, 1, 100),
                                                                                                                            ('MacBook Air M3', 1, '13英寸', '星光色', 9499.00, 30, 1, 50),
                                                                                                                            ('Nike Air Max', 2, 'US9', '白色', 899.00, 100, 1, 200),
                                                                                                                            ('咖啡机', 3, 'CM200', '黑色', 1299.00, 20, 1, 80),
                                                                                                                            ('编程书籍套装', 4, NULL, NULL, 199.00, 500, 1, 300);

-- 插入示例地址数据
INSERT INTO `address` (`address`, `user_id`, `receiver_name`, `receiver_phone`, `is_default`) VALUES
                                                                                                  ('北京市朝阳区xxx街道xxx号', 1, '张三', '13900000000', 1),
                                                                                                  ('上海市浦东新区xxx路xxx号', 2, '李四', '13900000001', 1);

-- ====================================================
-- 13. 设置自增ID起始值
-- ====================================================
ALTER TABLE `admin` AUTO_INCREMENT = 100000;
ALTER TABLE `user` AUTO_INCREMENT = 100000;
ALTER TABLE `categories` AUTO_INCREMENT = 100;
ALTER TABLE `product` AUTO_INCREMENT = 1000;
ALTER TABLE `address` AUTO_INCREMENT = 1000;
ALTER TABLE `order` AUTO_INCREMENT = 10000;
ALTER TABLE `order_detail` AUTO_INCREMENT = 10000;
ALTER TABLE `cart` AUTO_INCREMENT = 1000;
ALTER TABLE `note` AUTO_INCREMENT = 1000;

-- ====================================================
-- 14. 启用外键检查
-- ====================================================
SET FOREIGN_KEY_CHECKS = 1;

-- ====================================================
-- 15. 显示表结构（可选）
-- ====================================================
-- SHOW TABLES;
-- SELECT '数据库初始化完成！' as message;

-- ====================================================
-- 使用说明：
-- 1. 执行此脚本前请确保已连接到MySQL数据库
-- 2. 如需创建新数据库，请取消注释第12-14行
-- 3. 默认管理员账号：admin/123456（超级管理员）
-- 4. 默认管理员账号：manager/123456（普通管理员）
-- 5. 测试用户账号：testuser/123456, demo/123456
-- 6. 所有表采用utf8mb4字符集，支持emoji表情
-- 7. 已设置合适的索引和外键约束
-- 8. 包含基础的示例数据
-- ====================================================
