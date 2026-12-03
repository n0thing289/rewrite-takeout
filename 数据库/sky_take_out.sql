/*
 Navicat Premium Data Transfer

 Source Server         : imamh
 Source Server Type    : MySQL
 Source Server Version : 50719
 Source Host           : localhost:3306
 Source Schema         : sky_take_out

 Target Server Type    : MySQL
 Target Server Version : 50719
 File Encoding         : 65001

 Date: 20/03/2026 17:01:04
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for address_book
-- ----------------------------
DROP TABLE IF EXISTS `address_book`;
CREATE TABLE `address_book`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint(20) NOT NULL COMMENT '用户id',
  `consignee` varchar(50) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '收货人',
  `sex` varchar(2) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '性别',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '手机号',
  `province_code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省级区划编号',
  `province_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省级名称',
  `city_code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '市级区划编号',
  `city_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '市级名称',
  `district_code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区级区划编号',
  `district_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区级名称',
  `detail` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '详细地址',
  `label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标签',
  `is_default` tinyint(1) NOT NULL DEFAULT 0 COMMENT '默认 0 否 1是',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '地址簿' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of address_book
-- ----------------------------
INSERT INTO `address_book` VALUES (1, 1, '黄开开', '0', '18928370646', '44', '广东省', '4413', '惠州市', '441302', '惠城区', '惠州工程职业学院', '3', 0);

-- ----------------------------
-- Table structure for category
-- ----------------------------
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型   1 菜品分类 2 套餐分类',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '分类名称',
  `sort` int(11) NOT NULL DEFAULT 0 COMMENT '顺序',
  `status` int(11) NULL DEFAULT NULL COMMENT '分类状态 0:禁用，1:启用',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint(20) NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) NULL DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_category_name`(`name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '菜品及套餐分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of category
-- ----------------------------
INSERT INTO `category` VALUES (11, 1, '酒水饮料', 10, 1, '2022-06-09 22:09:18', '2026-03-12 15:31:15', 1, 1);
INSERT INTO `category` VALUES (12, 1, '传统主食', 9, 1, '2022-06-09 22:09:32', '2022-06-09 22:18:53', 1, 1);
INSERT INTO `category` VALUES (13, 2, '人气套餐', 12, 1, '2022-06-09 22:11:38', '2022-06-10 11:04:40', 1, 1);
INSERT INTO `category` VALUES (15, 2, '商务套餐', 13, 1, '2022-06-09 22:14:10', '2022-06-10 11:04:48', 1, 1);
INSERT INTO `category` VALUES (16, 1, '蜀味烤鱼', 4, 1, '2022-06-09 22:15:37', '2022-08-31 14:27:25', 1, 1);
INSERT INTO `category` VALUES (17, 1, '蜀味牛蛙', 5, 1, '2022-06-09 22:16:14', '2022-08-31 14:39:44', 1, 1);
INSERT INTO `category` VALUES (18, 1, '特色蒸菜', 6, 1, '2022-06-09 22:17:42', '2022-06-09 22:17:42', 1, 1);
INSERT INTO `category` VALUES (19, 1, '新鲜时蔬', 7, 1, '2022-06-09 22:18:12', '2022-06-09 22:18:28', 1, 1);
INSERT INTO `category` VALUES (20, 1, '水煮鱼', 8, 1, '2022-06-09 22:22:29', '2022-06-09 22:23:45', 1, 1);
INSERT INTO `category` VALUES (21, 1, '汤类', 11, 1, '2022-06-10 10:51:47', '2022-06-10 10:51:47', 1, 1);
INSERT INTO `category` VALUES (22, 1, '测试分类1', 0, 1, '2025-12-25 15:49:46', '2025-12-25 15:49:50', 1, 1);
INSERT INTO `category` VALUES (24, 2, '测试套餐分类', 1, 1, '2026-03-13 11:06:48', NULL, 1, NULL);

-- ----------------------------
-- Table structure for dish
-- ----------------------------
DROP TABLE IF EXISTS `dish`;
CREATE TABLE `dish`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '菜品名称',
  `category_id` bigint(20) NOT NULL COMMENT '菜品分类id',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '菜品价格',
  `image` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '图片',
  `description` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '描述信息',
  `status` int(11) NULL DEFAULT 1 COMMENT '0 停售 1 起售',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint(20) NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) NULL DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_dish_name`(`name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 74 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '菜品' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dish
-- ----------------------------
INSERT INTO `dish` VALUES (46, '王老吉', 11, 6.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/3cda151e-baa6-4e15-830c-8248826ba3d7.jfif', '', 1, '2022-06-09 22:40:47', '2024-04-24 12:49:24', 1, 1);
INSERT INTO `dish` VALUES (47, '北冰洋', 11, 4.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/f75208ef-e036-4a27-9a15-2e471d1822f3.jfif', '还是小时候的味道', 1, '2022-06-10 09:18:49', '2024-04-23 21:29:35', 1, 1);
INSERT INTO `dish` VALUES (48, '雪花啤酒', 11, 4.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/bc1ac07f-4697-48d2-8bec-f32f6370ace7.jfif', '', 1, '2022-06-10 09:22:54', '2024-04-23 21:29:25', 1, 1);
INSERT INTO `dish` VALUES (49, '米饭', 12, 2.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/11f1fdd7-d1c3-424f-a280-b804b44419c0.jfif', '精选五常大米', 1, '2022-06-10 09:30:17', '2024-04-23 21:29:15', 1, 1);
INSERT INTO `dish` VALUES (50, '馒头', 12, 1.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/0b96372f-845c-45eb-98ab-d90f0a521e5b.jfif', '优质面粉', 1, '2022-06-10 09:34:28', '2024-04-23 21:28:59', 1, 1);
INSERT INTO `dish` VALUES (51, '老坛酸菜鱼', 20, 56.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/9bbe6796-6fdb-4063-bc0b-c33ee4b8a3ec.jfif', '原料：汤，草鱼，酸菜', 1, '2022-06-10 09:40:51', '2024-04-23 21:28:44', 1, 1);
INSERT INTO `dish` VALUES (52, '经典酸菜鮰鱼', 20, 66.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/2aed18e1-4306-4e3c-a669-d108417e4e84.jfif', '原料：酸菜，江团，鮰鱼', 1, '2022-06-10 09:46:02', '2024-04-23 21:28:33', 1, 1);
INSERT INTO `dish` VALUES (53, '蜀味水煮草鱼', 20, 38.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/2692b042-6fbe-4914-94f1-91282c64fffe.jfif', '原料：草鱼，汤', 1, '2022-06-10 09:48:37', '2024-04-23 21:28:21', 1, 1);
INSERT INTO `dish` VALUES (54, '清炒小油菜', 19, 18.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/5889f580-6c48-492a-8c01-52f3ab9fcf4b.jfif', '原料：小油菜', 1, '2022-06-10 09:51:46', '2024-04-23 21:28:08', 1, 1);
INSERT INTO `dish` VALUES (55, '蒜蓉娃娃菜', 19, 18.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/20c9317e-9ae4-4030-b1ad-b080bb36c771.jfif', '原料：蒜，娃娃菜', 1, '2022-06-10 09:53:37', '2024-04-23 21:27:56', 1, 1);
INSERT INTO `dish` VALUES (56, '清炒西兰花', 19, 18.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/a9506b03-2aa1-4499-b5a4-37929509afe0.jfif', '原料：西兰花', 1, '2022-06-10 09:55:44', '2024-04-23 21:27:44', 1, 1);
INSERT INTO `dish` VALUES (57, '炝炒圆白菜', 19, 18.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/861143b2-a3fb-42c1-85df-d34397c90134.jfif', '原料：圆白菜', 1, '2022-06-10 09:58:35', '2024-04-23 21:27:33', 1, 1);
INSERT INTO `dish` VALUES (58, '清蒸鲈鱼', 18, 98.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/9c28b670-5a75-4698-9c81-8a9583951d28.jfif', '原料：鲈鱼', 1, '2022-06-10 10:12:28', '2024-04-23 21:27:17', 1, 1);
INSERT INTO `dish` VALUES (59, '东坡肘子', 18, 138.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/f983de64-3798-4233-99d8-f1bd4b3c5e48.jfif', '原料：猪肘棒', 1, '2022-06-10 10:24:03', '2024-04-23 21:27:03', 1, 1);
INSERT INTO `dish` VALUES (60, '梅菜扣肉', 18, 58.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/ea613ef7-ca97-453d-9b94-abccf169c1f8.jfif', '原料：猪肉，梅菜', 1, '2022-06-10 10:26:03', '2024-04-23 21:26:51', 1, 1);
INSERT INTO `dish` VALUES (61, '剁椒鱼头', 18, 66.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/cb64fa97-e1dd-457f-b339-416443e18871.jfif', '原料：鲢鱼，剁椒', 1, '2022-06-10 10:28:54', '2024-04-23 21:26:39', 1, 1);
INSERT INTO `dish` VALUES (62, '金汤酸菜牛蛙', 17, 88.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/10e6a90b-daa3-4602-875c-a14e729fefa7.jfif', '原料：鲜活牛蛙，酸菜', 1, '2022-06-10 10:33:05', '2024-04-23 21:26:29', 1, 1);
INSERT INTO `dish` VALUES (63, '香锅牛蛙', 17, 88.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/d4ac449c-d275-4c16-bf50-7ac2078cb3a5.jfif', '配料：鲜活牛蛙，莲藕，青笋', 1, '2022-06-10 10:35:40', '2024-04-23 21:26:18', 1, 1);
INSERT INTO `dish` VALUES (64, '馋嘴牛蛙', 17, 88.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/c20d09b3-0efb-4748-815c-0737f4595ae1.jfif', '配料：鲜活牛蛙，丝瓜，黄豆芽', 1, '2022-06-10 10:37:52', '2024-04-23 21:26:05', 1, 1);
INSERT INTO `dish` VALUES (65, '草鱼2斤', 16, 68.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/6d65855c-3c26-48d4-bdd5-c2e3be92ce03.jfif', '原料：草鱼，黄豆芽，莲藕', 1, '2022-06-10 10:41:08', '2024-04-23 21:25:52', 1, 1);
INSERT INTO `dish` VALUES (66, '江团鱼2斤', 16, 119.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/8828dbec-4326-4987-b7ef-d005713ea6b9.jfif', '配料：江团鱼，黄豆芽，莲藕', 1, '2022-06-10 10:42:42', '2024-04-23 21:25:39', 1, 1);
INSERT INTO `dish` VALUES (67, '鮰鱼2斤', 16, 72.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/e41af653-2c6e-49e0-81bf-2c0594a2d270.jfif', '原料：鮰鱼，黄豆芽，莲藕', 1, '2022-06-10 10:43:56', '2024-04-23 21:25:25', 1, 1);
INSERT INTO `dish` VALUES (68, '鸡蛋汤', 21, 4.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/83bc036c-a49b-4b85-9ad7-fd2de4879abe.jfif', '配料：鸡蛋，紫菜', 1, '2022-06-10 10:54:25', '2024-04-24 12:30:35', 1, 1);
INSERT INTO `dish` VALUES (69, '平菇豆腐汤', 21, 6.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/d95a8aa1-da0b-4da6-8db5-d024e9ddc120.jpg', '配料：豆腐，平菇', 1, '2022-06-10 10:55:02', '2024-04-23 21:23:54', 1, 1);
INSERT INTO `dish` VALUES (71, '雨姐', 22, 9.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/d981fc67-98df-440b-be9a-8855fb54fb42.webp', '', 1, '2026-03-13 10:49:38', NULL, 1, NULL);
INSERT INTO `dish` VALUES (72, '老蒯', 22, 9.00, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/0189301e-4316-49a5-9741-f98d7bba7fac.jfif', '', 1, '2026-03-13 10:50:07', NULL, 1, NULL);
INSERT INTO `dish` VALUES (73, '陈毅扬', 22, 9.90, 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/4a93bc0f-3a61-4cc7-a048-19458343aa82.png', '我是陈毅杨大帅哥，快来点我吧~', 1, '2026-03-19 14:59:51', NULL, 1, NULL);

-- ----------------------------
-- Table structure for dish_flavor
-- ----------------------------
DROP TABLE IF EXISTS `dish_flavor`;
CREATE TABLE `dish_flavor`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dish_id` bigint(20) NOT NULL COMMENT '菜品',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '口味名称',
  `value` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '口味数据list',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 124 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '菜品口味关系表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dish_flavor
-- ----------------------------
INSERT INTO `dish_flavor` VALUES (40, 10, '甜味', '[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]');
INSERT INTO `dish_flavor` VALUES (41, 7, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (42, 7, '温度', '[\"热饮\",\"常温\",\"去冰\",\"少冰\",\"多冰\"]');
INSERT INTO `dish_flavor` VALUES (45, 6, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (46, 6, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (47, 5, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (48, 5, '甜味', '[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]');
INSERT INTO `dish_flavor` VALUES (49, 2, '甜味', '[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]');
INSERT INTO `dish_flavor` VALUES (50, 4, '甜味', '[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]');
INSERT INTO `dish_flavor` VALUES (51, 3, '甜味', '[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]');
INSERT INTO `dish_flavor` VALUES (52, 3, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (86, 52, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (87, 52, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (88, 51, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (89, 51, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (92, 53, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (93, 53, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (94, 54, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\"]');
INSERT INTO `dish_flavor` VALUES (95, 56, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (96, 57, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (97, 60, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');
INSERT INTO `dish_flavor` VALUES (101, 66, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (102, 67, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (103, 65, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (108, 1, '陆燕', 'id culpa elit sed Lorem');
INSERT INTO `dish_flavor` VALUES (109, 1, '宦子豪', 'elit nostrud veniam ea');
INSERT INTO `dish_flavor` VALUES (110, 1, '陆燕', 'id culpa elit sed Lorem');
INSERT INTO `dish_flavor` VALUES (111, 1, '宦子豪', 'elit nostrud veniam ea');
INSERT INTO `dish_flavor` VALUES (112, 78, '陆燕', 'id culpa elit sed Lorem');
INSERT INTO `dish_flavor` VALUES (113, 78, '宦子豪', 'elit nostrud veniam ea');
INSERT INTO `dish_flavor` VALUES (114, 1, '陆燕', 'id culpa elit sed Lorem');
INSERT INTO `dish_flavor` VALUES (115, 1, '宦子豪', 'elit nostrud veniam ea');
INSERT INTO `dish_flavor` VALUES (118, 71, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (119, 72, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (120, 73, '辣度', '[\"不辣\",\"微辣\",\"中辣\",\"重辣\"]');
INSERT INTO `dish_flavor` VALUES (121, 73, '甜味', '[\"无糖\",\"少糖\",\"半糖\",\"多糖\",\"全糖\"]');
INSERT INTO `dish_flavor` VALUES (122, 73, '温度', '[\"热饮\",\"常温\",\"去冰\",\"少冰\",\"多冰\"]');
INSERT INTO `dish_flavor` VALUES (123, 73, '忌口', '[\"不要葱\",\"不要蒜\",\"不要香菜\",\"不要辣\"]');

-- ----------------------------
-- Table structure for employee
-- ----------------------------
DROP TABLE IF EXISTS `employee`;
CREATE TABLE `employee`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '姓名',
  `username` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '用户名',
  `password` varchar(64) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '密码',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '手机号',
  `sex` varchar(2) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '性别',
  `id_number` varchar(18) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '身份证号',
  `status` int(11) NOT NULL DEFAULT 1 COMMENT '状态 0:禁用，1:启用',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint(20) NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) NULL DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 45 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '员工信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of employee
-- ----------------------------
INSERT INTO `employee` VALUES (1, '管理员', 'admin', 'e10adc3949ba59abbe56e057f20f883e', '13812312312', '1', '110101199001010047', 1, '2022-02-15 15:51:20', '2025-12-23 15:07:47', 10, 1);
INSERT INTO `employee` VALUES (2, 'test1', 'test', 'e10adc3949ba59abbe56e057f20f883e', '13412341234', '2', '123456789123456', 1, '2024-05-07 20:41:48', '2026-03-12 11:12:54', 1, 1);
INSERT INTO `employee` VALUES (10, '心电技革矿管', '董涛', 'e10adc3949ba59abbe56e057f20f883e', '13572646201', '0', '84', 1, NULL, NULL, NULL, NULL);
INSERT INTO `employee` VALUES (35, '称中要除', '赖娟', 'e10adc3949ba59abbe56e057f20f883e', '18618493512', '0', '59', 1, NULL, NULL, NULL, NULL);
INSERT INTO `employee` VALUES (37, '持学成导约', '毛霞', 'e10adc3949ba59abbe56e057f20f883e', '19845627176', '0', '86', 1, NULL, NULL, NULL, NULL);
INSERT INTO `employee` VALUES (38, '据属能以问属', '田丽', 'e10adc3949ba59abbe56e057f20f883e', '18173473384', '1', '8', 1, NULL, NULL, NULL, NULL);
INSERT INTO `employee` VALUES (39, '用社件种', '孙娟', 'e10adc3949ba59abbe56e057f20f883e', '18188426916', '1', '53', 1, NULL, NULL, NULL, NULL);
INSERT INTO `employee` VALUES (43, '夫敬阳', '蒯治文', '2c216b1ba5e33a27eb6d3df7de7f8c36', '12345678912', '0', '11111111111111111', 1, '2025-12-23 10:37:07', '2025-12-23 11:03:57', 1, 1);
INSERT INTO `employee` VALUES (44, '1111', '1111', 'e10adc3949ba59abbe56e057f20f883e', '18928370646', '1', '111111111111111111', 1, '2026-03-12 11:32:21', NULL, 1, NULL);

-- ----------------------------
-- Table structure for order_detail
-- ----------------------------
DROP TABLE IF EXISTS `order_detail`;
CREATE TABLE `order_detail`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '名字',
  `image` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '图片',
  `order_id` bigint(20) NOT NULL COMMENT '订单id',
  `dish_id` bigint(20) NULL DEFAULT NULL COMMENT '菜品id',
  `setmeal_id` bigint(20) NULL DEFAULT NULL COMMENT '套餐id',
  `dish_flavor` varchar(50) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '口味',
  `number` int(11) NOT NULL DEFAULT 1 COMMENT '数量',
  `amount` decimal(10, 2) NOT NULL COMMENT '金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '订单明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_detail
-- ----------------------------
INSERT INTO `order_detail` VALUES (19, '雨姐', 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/d981fc67-98df-440b-be9a-8855fb54fb42.webp', 34, 71, NULL, '不辣', 1, 9.00);
INSERT INTO `order_detail` VALUES (20, '陈毅扬', 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/4a93bc0f-3a61-4cc7-a048-19458343aa82.png', 35, 73, NULL, '重辣,全糖,多冰,不要香菜', 1, 9.90);

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `number` varchar(50) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '订单号',
  `status` int(11) NOT NULL DEFAULT 1 COMMENT '订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消 7退款',
  `user_id` bigint(20) NOT NULL COMMENT '下单用户',
  `address_book_id` bigint(20) NOT NULL COMMENT '地址id',
  `order_time` datetime(0) NOT NULL COMMENT '下单时间',
  `checkout_time` datetime(0) NULL DEFAULT NULL COMMENT '结账时间',
  `pay_method` int(11) NOT NULL DEFAULT 1 COMMENT '支付方式 1微信,2支付宝',
  `pay_status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '支付状态 0未支付 1已支付 2退款',
  `amount` decimal(10, 2) NOT NULL COMMENT '实收金额',
  `remark` varchar(100) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '备注',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '手机号',
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '地址',
  `user_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '用户名称',
  `consignee` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '收货人',
  `cancel_reason` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '订单取消原因',
  `rejection_reason` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '订单拒绝原因',
  `cancel_time` datetime(0) NULL DEFAULT NULL COMMENT '订单取消时间',
  `estimated_delivery_time` datetime(0) NULL DEFAULT NULL COMMENT '预计送达时间',
  `delivery_status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '配送状态  1立即送出  0选择具体时间',
  `delivery_time` datetime(0) NULL DEFAULT NULL COMMENT '送达时间',
  `pack_amount` int(11) NULL DEFAULT NULL COMMENT '打包费',
  `tableware_number` int(11) NULL DEFAULT NULL COMMENT '餐具数量',
  `tableware_status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '餐具数量状态  1按餐量提供  0选择具体数量',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 36 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of orders
-- ----------------------------
INSERT INTO `orders` VALUES (34, '1773890073058', 5, 1, 1, '2026-03-19 11:14:33', '2026-03-19 11:14:35', 1, 1, 16.00, '', '18928370646', '广东省惠州市惠城区惠州工程职业学院', NULL, '黄开开', NULL, NULL, NULL, '2026-03-19 12:14:00', 0, '2026-03-19 14:52:00', 1, 0, 0);
INSERT INTO `orders` VALUES (35, '1773903650958', 2, 1, 1, '2026-03-19 15:00:51', '2026-03-19 15:00:53', 1, 1, 16.90, '', '18928370646', '广东省惠州市惠城区惠州工程职业学院', NULL, '黄开开', NULL, NULL, NULL, '2026-03-19 16:00:00', 0, NULL, 1, 0, 0);

-- ----------------------------
-- Table structure for setmeal
-- ----------------------------
DROP TABLE IF EXISTS `setmeal`;
CREATE TABLE `setmeal`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `category_id` bigint(20) NOT NULL COMMENT '菜品分类id',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NOT NULL COMMENT '套餐名称',
  `price` decimal(10, 2) NOT NULL COMMENT '套餐价格',
  `status` int(11) NULL DEFAULT 1 COMMENT '售卖状态 0:停售 1:起售',
  `description` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '描述信息',
  `image` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '图片',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint(20) NULL DEFAULT NULL COMMENT '创建人',
  `update_user` bigint(20) NULL DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_setmeal_name`(`name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '套餐' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of setmeal
-- ----------------------------
INSERT INTO `setmeal` VALUES (1, 1, '王老吉套餐', 20.00, 1, '王老吉500ml x12', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `setmeal` VALUES (2, 24, '东北往事6', 99.00, 1, 'xm', 'https://sky-take-out-weikai.oss-cn-shenzhen.aliyuncs.com/3995c238-35df-405f-9b8f-259e801bf246.png', '2026-03-13 11:08:19', '2026-03-13 11:28:51', 1, 1);

-- ----------------------------
-- Table structure for setmeal_dish
-- ----------------------------
DROP TABLE IF EXISTS `setmeal_dish`;
CREATE TABLE `setmeal_dish`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `setmeal_id` bigint(20) NULL DEFAULT NULL COMMENT '套餐id',
  `dish_id` bigint(20) NULL DEFAULT NULL COMMENT '菜品id',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '菜品名称 （冗余字段）',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '菜品单价（冗余字段）',
  `copies` int(11) NULL DEFAULT NULL COMMENT '菜品份数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 84 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '套餐菜品关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of setmeal_dish
-- ----------------------------
INSERT INTO `setmeal_dish` VALUES (76, 1, 46, '王老吉', 244.15, 39);
INSERT INTO `setmeal_dish` VALUES (77, 5, NULL, NULL, NULL, NULL);
INSERT INTO `setmeal_dish` VALUES (82, 2, 72, '老蒯', 9.00, 1);
INSERT INTO `setmeal_dish` VALUES (83, 2, 71, '雨姐', 9.00, 1);

-- ----------------------------
-- Table structure for shopping_cart
-- ----------------------------
DROP TABLE IF EXISTS `shopping_cart`;
CREATE TABLE `shopping_cart`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '商品名称',
  `image` varchar(255) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '图片',
  `user_id` bigint(20) NOT NULL COMMENT '主键',
  `dish_id` bigint(20) NULL DEFAULT NULL COMMENT '菜品id',
  `setmeal_id` bigint(20) NULL DEFAULT NULL COMMENT '套餐id',
  `dish_flavor` varchar(50) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '口味',
  `number` int(11) NOT NULL DEFAULT 1 COMMENT '数量',
  `amount` decimal(10, 2) NOT NULL COMMENT '金额',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '购物车' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shopping_cart
-- ----------------------------

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `openid` varchar(45) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '微信用户唯一标识',
  `name` varchar(32) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '手机号',
  `sex` varchar(2) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '性别',
  `id_number` varchar(18) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '身份证号',
  `avatar` varchar(500) CHARACTER SET utf8 COLLATE utf8_bin NULL DEFAULT NULL COMMENT '头像',
  `create_time` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_bin COMMENT = '用户信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'oqHYQ7fxtJX3WS9Bc6JsApAkz2WA', NULL, NULL, NULL, NULL, NULL, '2026-03-19 09:51:23');

SET FOREIGN_KEY_CHECKS = 1;
