/*
 Navicat Premium Data Transfer

 Source Server         : test1
 Source Server Type    : MySQL
 Source Server Version : 50726 (5.7.26)
 Source Host           : localhost:3306
 Source Schema         : score

 Target Server Type    : MySQL
 Target Server Version : 50726 (5.7.26)
 File Encoding         : 65001

 Date: 19/12/2025 10:57:48
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_score
-- ----------------------------
DROP TABLE IF EXISTS `t_score`;
CREATE TABLE `t_score`  (
  `score_id` int(11) NOT NULL AUTO_INCREMENT,
  `score_value` int(11) NULL DEFAULT NULL COMMENT '成绩值',
  `score_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '成绩类别1习题 2测验 3考试',
  `student_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`score_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 59 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '学生成绩表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_score
-- ----------------------------
-- 张博阳 (123456) - 优秀学生
INSERT INTO `t_score` VALUES (8, 100, '1', 123456);
INSERT INTO `t_score` VALUES (9, 100, '2', 123456);
INSERT INTO `t_score` VALUES (10, 100, '3', 123456);

-- 甲 (202501) - 良好学生
INSERT INTO `t_score` VALUES (11, 90, '1', 202501);
INSERT INTO `t_score` VALUES (13, 85, '2', 202501);
INSERT INTO `t_score` VALUES (14, 88, '3', 202501);

-- 张三 (202502) - 及格学生
INSERT INTO `t_score` VALUES (12, 60, '2', 202502);
INSERT INTO `t_score` VALUES (15, 65, '1', 202502);
INSERT INTO `t_score` VALUES (16, 70, '3', 202502);

-- 李四 (202503) - 优秀学生
INSERT INTO `t_score` VALUES (17, 95, '1', 202503);
INSERT INTO `t_score` VALUES (18, 92, '2', 202503);
INSERT INTO `t_score` VALUES (19, 90, '3', 202503);

-- 王五 (202504) - 不及格学生
INSERT INTO `t_score` VALUES (20, 55, '1', 202504);
INSERT INTO `t_score` VALUES (21, 50, '2', 202504);
INSERT INTO `t_score` VALUES (22, 45, '3', 202504);

-- 马六 (202505) - 良好学生
INSERT INTO `t_score` VALUES (23, 85, '1', 202505);
INSERT INTO `t_score` VALUES (24, 80, '2', 202505);
INSERT INTO `t_score` VALUES (25, 82, '3', 202505);

-- lisa (202506) - 优秀学生
INSERT INTO `t_score` VALUES (26, 98, '1', 202506);
INSERT INTO `t_score` VALUES (27, 95, '2', 202506);
INSERT INTO `t_score` VALUES (28, 96, '3', 202506);

-- arike (202507) - 及格学生
INSERT INTO `t_score` VALUES (29, 70, '1', 202507);
INSERT INTO `t_score` VALUES (30, 68, '2', 202507);
INSERT INTO `t_score` VALUES (31, 72, '3', 202507);

-- 测试数据 (202508) - 不及格学生
INSERT INTO `t_score` VALUES (32, 40, '1', 202508);
INSERT INTO `t_score` VALUES (33, 45, '2', 202508);
INSERT INTO `t_score` VALUES (34, 50, '3', 202508);

-- 袁华 (202510) - 优秀学生
INSERT INTO `t_score` VALUES (35, 92, '1', 202510);
INSERT INTO `t_score` VALUES (36, 90, '2', 202510);
INSERT INTO `t_score` VALUES (37, 93, '3', 202510);

-- 袁大头 (202511) - 良好学生
INSERT INTO `t_score` VALUES (38, 88, '1', 202511);
INSERT INTO `t_score` VALUES (39, 85, '2', 202511);
INSERT INTO `t_score` VALUES (40, 87, '3', 202511);

-- 都是 (202512) - 及格学生
INSERT INTO `t_score` VALUES (41, 65, '1', 202512);
INSERT INTO `t_score` VALUES (42, 70, '2', 202512);
INSERT INTO `t_score` VALUES (43, 68, '3', 202512);

-- lisi (202513) - 优秀学生
INSERT INTO `t_score` VALUES (44, 96, '1', 202513);
INSERT INTO `t_score` VALUES (45, 94, '2', 202513);
INSERT INTO `t_score` VALUES (46, 95, '3', 202513);

-- 黄三 (202514) - 不及格学生
INSERT INTO `t_score` VALUES (47, 48, '1', 202514);
INSERT INTO `t_score` VALUES (48, 52, '2', 202514);
INSERT INTO `t_score` VALUES (49, 50, '3', 202514);

-- 李达 (202515) - 良好学生
INSERT INTO `t_score` VALUES (50, 82, '1', 202515);
INSERT INTO `t_score` VALUES (51, 80, '2', 202515);
INSERT INTO `t_score` VALUES (52, 84, '3', 202515);

-- 大神给回复 (202516) - 及格学生
INSERT INTO `t_score` VALUES (53, 72, '1', 202516);
INSERT INTO `t_score` VALUES (54, 75, '2', 202516);
INSERT INTO `t_score` VALUES (55, 73, '3', 202516);

-- 李思思 (2025029) - 优秀学生
INSERT INTO `t_score` VALUES (56, 99, '1', 2025029);
INSERT INTO `t_score` VALUES (57, 97, '2', 2025029);
INSERT INTO `t_score` VALUES (58, 98, '3', 2025029);

-- ----------------------------
-- Table structure for t_class
-- ----------------------------
DROP TABLE IF EXISTS `t_class`;
CREATE TABLE `t_class`  (
  `class_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '班级ID',
  `class_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '班级名称',
  `class_grade` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '年级',
  PRIMARY KEY (`class_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '班级表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for t_student
-- ----------------------------
DROP TABLE IF EXISTS `t_student`;
CREATE TABLE `t_student`  (
  `student_no` int(11) NOT NULL COMMENT '学号',
  `student_name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `student_sex` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '性别',
  `stu_pass` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `class_id` int(11) NULL DEFAULT NULL COMMENT '班级ID',
  PRIMARY KEY (`student_no`) USING BTREE,
  INDEX `fk_class` (`class_id`) USING BTREE,
  CONSTRAINT `fk_class` FOREIGN KEY (`class_id`) REFERENCES `t_class` (`class_id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_class
-- ----------------------------
INSERT INTO `t_class` VALUES (1, '计算机1班', '2024级');
INSERT INTO `t_class` VALUES (2, '计算机2班', '2024级');
INSERT INTO `t_class` VALUES (3, '软件工程1班', '2024级');

-- ----------------------------
-- Records of t_student
-- ----------------------------
INSERT INTO `t_student` VALUES (123456, '张博阳', '男', '123456', 1);
INSERT INTO `t_student` VALUES (202501, '甲', '女', '123456', 1);
INSERT INTO `t_student` VALUES (202502, '张三', '男', '123456', 1);
INSERT INTO `t_student` VALUES (202503, '李四', '男', '123456', 2);
INSERT INTO `t_student` VALUES (202504, '王五', '男', '123456', 2);
INSERT INTO `t_student` VALUES (202505, '马六', '女', '123456', 2);
INSERT INTO `t_student` VALUES (202506, 'lisa', '女', '123456', 3);
INSERT INTO `t_student` VALUES (202507, 'arike', '男', '123456', 3);
INSERT INTO `t_student` VALUES (202508, '测试数据', '男', '123456', 1);
INSERT INTO `t_student` VALUES (202510, '袁华', '男', '123456', 2);
INSERT INTO `t_student` VALUES (202511, '袁大头', '男', '123456', 3);
INSERT INTO `t_student` VALUES (202512, '都是', '男', '123456', 1);
INSERT INTO `t_student` VALUES (202513, 'lisi', '男', '123456', 2);
INSERT INTO `t_student` VALUES (202514, '黄三', '男', '123456', 3);
INSERT INTO `t_student` VALUES (202515, '李达', '男', '123456', 1);
INSERT INTO `t_student` VALUES (202516, '大神给回复', '男', '123456', 2);
INSERT INTO `t_student` VALUES (2025029, '李思思', '女', '123456', 3);

-- ----------------------------
-- Table structure for t_user
-- ----------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user`  (
  `user_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `pass_word` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO `t_user` VALUES (1, 'admin', '123456');

SET FOREIGN_KEY_CHECKS = 1;
