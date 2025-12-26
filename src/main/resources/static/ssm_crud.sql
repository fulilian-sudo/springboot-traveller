/*
 Navicat Premium Data Transfer

 Source Server         : data
 Source Server Type    : MySQL
 Source Server Version : 80044 (8.0.44)
 Source Host           : localhost:3306
 Source Schema         : ssm_crud

 Target Server Type    : MySQL
 Target Server Version : 80044 (8.0.44)
 File Encoding         : 65001

 Date: 26/12/2025 10:53:24
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for books
-- ----------------------------
DROP TABLE IF EXISTS `books`;
CREATE TABLE `books`  (
  `bookID` int NOT NULL AUTO_INCREMENT COMMENT '书id',
  `bookName` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '书名',
  `bookCounts` int NOT NULL COMMENT '数量',
  `detail` varchar(200) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '描述',
  PRIMARY KEY (`bookID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of books
-- ----------------------------
BEGIN;
INSERT INTO `books` (`bookID`, `bookName`, `bookCounts`, `detail`) VALUES (1, 'Java', 1, '从入门到入土'), (2, 'MySQL', 10, '从删库到跑路'), (3, 'Linux', 5, '从入门到精通');
COMMIT;

-- ----------------------------
-- Table structure for member
-- ----------------------------
DROP TABLE IF EXISTS `member`;
CREATE TABLE `member`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `mname` varchar(25) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `nickName` varchar(25) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `mphoneNum` varchar(25) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `email` varchar(25) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of member
-- ----------------------------
BEGIN;
INSERT INTO `member` (`id`, `mname`, `nickName`, `mphoneNum`, `email`) VALUES (1, '张三', '小三', '13888889999', 'zhangsan@QQ.com'), (2, '李四', '小李', '15077887777', 'lisi@qq.com'), (3, '王五', '小五', '13789666677', 'wang@163.com'), (4, '赵六', '小六子', '13876457777', 'zhao@gmail.com');
COMMIT;

-- ----------------------------
-- Table structure for order_traveller
-- ----------------------------
DROP TABLE IF EXISTS `order_traveller`;
CREATE TABLE `order_traveller`  (
  `orderId` int NOT NULL COMMENT '订单id',
  `travellerId` int NOT NULL COMMENT '旅客id',
  PRIMARY KEY (`orderId`, `travellerId`) USING BTREE,
  INDEX `travellerId`(`travellerId` ASC) USING BTREE,
  CONSTRAINT `order_traveller_ibfk_1` FOREIGN KEY (`orderId`) REFERENCES `orders` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `order_traveller_ibfk_2` FOREIGN KEY (`travellerId`) REFERENCES `traveller` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of order_traveller
-- ----------------------------
BEGIN;
INSERT INTO `order_traveller` (`orderId`, `travellerId`) VALUES (68, 1), (73, 1), (74, 1), (72, 2), (74, 2), (72, 3), (74, 3), (71, 5), (71, 6), (72, 6), (73, 6);
COMMIT;

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `orderNum` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `orderTime` timestamp NULL DEFAULT NULL,
  `peopleCount` int NULL DEFAULT NULL,
  `orderDesc` varchar(500) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `payType` int NULL DEFAULT NULL COMMENT '支付方式（0 支付宝 1微信 2 其他',
  `orderStatus` int NULL DEFAULT NULL COMMENT '订单状态（0未支付1已支付）',
  `productId` int NULL DEFAULT NULL COMMENT '产品id外键',
  `memberId` int NULL DEFAULT NULL COMMENT '会员（联系人）id外键',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `fk_o_p`(`productId` ASC) USING BTREE,
  INDEX `fk_o_m`(`memberId` ASC) USING BTREE,
  CONSTRAINT `fk_o_m` FOREIGN KEY (`memberId`) REFERENCES `member` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_o_p` FOREIGN KEY (`productId`) REFERENCES `product` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 75 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of orders
-- ----------------------------
BEGIN;
INSERT INTO `orders` (`id`, `orderNum`, `orderTime`, `peopleCount`, `orderDesc`, `payType`, `orderStatus`, `productId`, `memberId`) VALUES (68, '1002', '2024-10-29 21:25:00', 2, '318你值得拥有', 0, 1, 32, 2), (71, '7788', '2025-09-01 22:55:00', 3, '3人行', 0, 1, 36, 4), (72, '1001', '2025-12-25 17:05:00', 3, '318你值得', 1, 1, 40, 2), (73, '251226', '2025-12-26 08:12:00', 3, '三亚精品路线', 0, 0, 39, 4), (74, '7890', '2025-12-26 09:24:00', 3, '湖北好啊', 0, 1, 38, 2);
COMMIT;

-- ----------------------------
-- Table structure for permission
-- ----------------------------
DROP TABLE IF EXISTS `permission`;
CREATE TABLE `permission`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `permissionName` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `url` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of permission
-- ----------------------------
BEGIN;
INSERT INTO `permission` (`id`, `permissionName`, `url`) VALUES (1, '角色管理', '/role/findAll'), (2, '资源权限管理', '/permission/findAll'), (3, '用户管理', '/user/findAll'), (4, '订单管理', '/order/findAll'), (5, '产品管理', '/product/findAll');
COMMIT;

-- ----------------------------
-- Table structure for product
-- ----------------------------
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `productNum` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `productName` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `cityName` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `departureTime` timestamp NULL DEFAULT NULL,
  `productPrice` double(11, 0) NULL DEFAULT NULL,
  `productDesc` varchar(250) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `productStatus` int NULL DEFAULT NULL COMMENT '状态（0关闭 1开启）',
  `did` int NULL DEFAULT NULL COMMENT '状态（0删除，1未删除）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 41 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of product
-- ----------------------------
BEGIN;
INSERT INTO `product` (`id`, `productNum`, `productName`, `cityName`, `departureTime`, `productPrice`, `productDesc`, `productStatus`, `did`) VALUES (32, '999', '日照三日游', '湖北', '2025-12-24 11:05:00', 480, '日照香啊', 1, 1), (36, '8899', '西藏', '湖北', '2025-12-21 22:05:00', 3180, '此生必驾318，欧耶！！！', 1, 1), (38, '8990', '湖北5日游', '北京', '2025-12-25 10:13:00', 999, '湖北有山有水', 1, NULL), (39, '1003', '三亚7日游', '湖北', '2025-12-26 08:11:00', 9999, '三亚棷子饭棷子鸡', 1, NULL), (40, '1003', '湖南7日精品游', '湖北', '2025-12-26 09:23:00', 321, '湖南有山月水', 1, NULL);
COMMIT;

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `roleName` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `roleDesc` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of role
-- ----------------------------
BEGIN;
INSERT INTO `role` (`id`, `roleName`, `roleDesc`) VALUES (1, 'ADMIN', '系统管理员'), (2, 'USER', '普通用户'), (3, 'manger', '班主任');
COMMIT;

-- ----------------------------
-- Table structure for role_permission
-- ----------------------------
DROP TABLE IF EXISTS `role_permission`;
CREATE TABLE `role_permission`  (
  `permissionId` int NOT NULL,
  `roleId` int NOT NULL,
  PRIMARY KEY (`permissionId`, `roleId`) USING BTREE,
  INDEX `roleId`(`roleId` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of role_permission
-- ----------------------------
BEGIN;
INSERT INTO `role_permission` (`permissionId`, `roleId`) VALUES (1, 1), (2, 1), (3, 1), (4, 1), (5, 1), (6, 1), (4, 2), (5, 2), (1, 3), (2, 3);
COMMIT;

-- ----------------------------
-- Table structure for syslog
-- ----------------------------
DROP TABLE IF EXISTS `syslog`;
CREATE TABLE `syslog`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `visitTime` datetime NULL DEFAULT NULL COMMENT '访问时间',
  `username` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '操作者用户名',
  `ip` varchar(40) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '访问ip',
  `url` varchar(40) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '访问资源url',
  `executionTime` int NULL DEFAULT NULL COMMENT '执行时长',
  `method` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '访问方法',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of syslog
-- ----------------------------
BEGIN;
INSERT INTO `syslog` (`id`, `visitTime`, `username`, `ip`, `url`, `executionTime`, `method`) VALUES (1, '2023-05-06 21:22:03', 'jack', '0:0:0:0:0:0:0:1', 'http://localhost:8080/to/login', 0, 'toPage1'), (2, '2023-05-06 21:22:04', 'jack', '0:0:0:0:0:0:0:1', 'http://localhost:8080/to/login', 0, 'toPage1');
COMMIT;

-- ----------------------------
-- Table structure for traveller
-- ----------------------------
DROP TABLE IF EXISTS `traveller`;
CREATE TABLE `traveller`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(25) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `sex` varchar(8) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `phoneNum` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `credentialsType` int NULL DEFAULT NULL COMMENT '证件类型 0身份证 1护照 2军官证',
  `credentialsNum` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '证件号码',
  `travellerType` int NULL DEFAULT NULL COMMENT '旅客类型(人群) 0 成人 1 儿童',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of traveller
-- ----------------------------
BEGIN;
INSERT INTO `traveller` (`id`, `name`, `sex`, `phoneNum`, `credentialsType`, `credentialsNum`, `travellerType`) VALUES (1, '赵龙', '男', '13140008888', 0, '411524199909091234', 0), (2, '小明', '男', '13140001111', 0, '411524199809091234', 1), (3, '小张', '男', '13140002222', 1, '789012345', 0), (4, '晴子', '女', '13140003333', 1, '567812345', 0), (5, '上校', '男', '13140004444', 2, '99999999999', 0), (6, '小豆子', '女', '13140005555', 0, '88888888888', 1);
COMMIT;

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `email` varchar(50) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `username` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `phoneNum` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `status` int NULL DEFAULT NULL COMMENT '状态0 未开启 1 开启',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of users
-- ----------------------------
BEGIN;
INSERT INTO `users` (`id`, `email`, `username`, `password`, `phoneNum`, `status`) VALUES (1, 'jack@126.com', 'jack', '$2a$10$oNLgK8HAMbfpIdMB915NwedwikfLDG1tRO5jJfnY/DPsuy3dXlKqy', '13140008888', 1), (2, 'rose@126.com', 'rose', '$2a$10$9HZoRINzNfHeSPY7rVVACOo9CKaOqkk90TSpFkHkrrS1YhNPoD3xe', '13140008888', 1), (3, '1234@16', 'yiyan', '$2a$10$fwDukBXj8PKcbkb/IKZBQu64BmdMGFzVBbFkhvRK/m.OcDNY67jue', '12155556666', 1), (4, 'xuxi@gmail.com', 'yanqi', '$2a$10$7bOlaEvLbM6ZbYQNnZQbyux1/CXInvsFJqrfRb02sUtNO8b0lQX0C', '13140008888', 1), (5, 'xuxiuyi@gmail.com', 'aaa', '$2a$10$qkQ3/3sb3kS4I9DDPR/hweohGgWmoU.An3YPKbb4Mezj6VnaAI7Jm', '13140009999', 1), (6, 'bbb@gmail.com', 'bbb', 'bbb', '13140000000', 1), (7, 'cccc@gmail.com', 'ccc', '$2a$10$jRLjf25dqLnqhafsouaIpOhpEruHf4wfUMuSQqRz0qww0tXsx7K..', '13140000000', 1), (9, 'test@test.com', 'test', '$2a$10$X.1lN2XbB7qK6V8nQ9rZYuY5jKlMn0Pq1R3sT4uV5w6x7y8z9A0B1C', '13800138000', 1);
COMMIT;

-- ----------------------------
-- Table structure for users_role
-- ----------------------------
DROP TABLE IF EXISTS `users_role`;
CREATE TABLE `users_role`  (
  `userId` int NOT NULL,
  `roleId` int NOT NULL,
  PRIMARY KEY (`userId`, `roleId`) USING BTREE,
  INDEX `roleId`(`roleId` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci;

-- ----------------------------
-- Records of users_role
-- ----------------------------
BEGIN;
INSERT INTO `users_role` (`userId`, `roleId`) VALUES (1, 1), (3, 1), (4, 1), (5, 1), (7, 1), (1, 2), (2, 2), (3, 2), (5, 2);
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
