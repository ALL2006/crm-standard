/*
 Navicat Premium Data Transfer

 Source Server         : Native
 Source Server Type    : MySQL
 Source Server Version : 90100
 Source Host           : localhost:3306
 Source Schema         : crm

 Target Server Type    : MySQL
 Target Server Version : 90100
 File Encoding         : 65001

 Date: 19/01/2026 15:46:38
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for crm_customer
-- ----------------------------
DROP TABLE IF EXISTS `crm_customer`;
CREATE TABLE `crm_customer`  (
  `customer_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '客户唯一标识ID（自增）',
  `customer_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户姓名/企业名称',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `wechat` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '微信号',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `industry` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所在行业',
  `customer_type` tinyint(1) NOT NULL COMMENT '客户类型（0=潜在客户，1=正式客户，2=忠诚客户）',
  `source_channel` tinyint(1) NOT NULL COMMENT '来源渠道（0=线上，1=线下，2=转介绍，3=投放）',
  `region` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所在地区（如省/市）',
  `create_salesman_id` int(0) NOT NULL COMMENT '创建人（关联销售人员ID）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '录入时间',
  `update_time` datetime(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '信息更新时间',
  `archive_status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '归档状态（0=未归档，1=已归档）',
  PRIMARY KEY (`customer_id`) USING BTREE,
  INDEX `idx_create_salesman`(`create_salesman_id`) USING BTREE COMMENT '创建人索引，优化查询',
  INDEX `idx_customer_type_region`(`customer_type`, `region`) USING BTREE COMMENT '客户类型+地区联合索引，适配归档查询',
  CONSTRAINT `fk_customer_salesman` FOREIGN KEY (`create_salesman_id`) REFERENCES `sys_salesman` (`salesman_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户基础信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of crm_customer
-- ----------------------------
INSERT INTO `crm_customer` VALUES (1, '赵潜在', '13900139001', 'zhaoqian123', 'zhao@test.com', '互联网', 0, 3, '北京市', 2, '2026-01-19 15:46:10', NULL, 1);
INSERT INTO `crm_customer` VALUES (2, '钱正式', '13900139002', 'qianzhengshi', 'qian@test.com', '教育', 1, 2, '上海市', 2, '2026-01-19 15:46:10', NULL, 1);
INSERT INTO `crm_customer` VALUES (3, '孙忠诚', '13900139003', 'sunzhongcheng', 'sun@test.com', '金融', 2, 1, '广州市', 3, '2026-01-19 15:46:10', NULL, 1);
INSERT INTO `crm_customer` VALUES (4, '周潜在', '13900139004', 'zhouqian456', 'zhou@test.com', '电商', 0, 0, '深圳市', 4, '2026-01-19 15:46:10', NULL, 1);
INSERT INTO `crm_customer` VALUES (5, '吴正式', '13900139005', 'wuzhengshi', 'wu@test.com', '医疗', 1, 3, '杭州市', 3, '2026-01-19 15:46:10', NULL, 1);

-- ----------------------------
-- Table structure for crm_customer_grade
-- ----------------------------
DROP TABLE IF EXISTS `crm_customer_grade`;
CREATE TABLE `crm_customer_grade`  (
  `grade_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '分级记录唯一标识ID（自增）',
  `customer_id` int(0) NOT NULL COMMENT '关联客户ID（仅正式/忠诚客户）',
  `customer_grade` tinyint(1) NOT NULL COMMENT '客户等级（0=普通客户，1=重点客户，2=忠诚客户）',
  `transaction_amount` decimal(12, 2) NULL DEFAULT NULL COMMENT '成交金额（分级依据）',
  `cooperation_times` int(0) NULL DEFAULT NULL COMMENT '合作频次（分级依据）',
  `follow_priority` tinyint(1) NOT NULL DEFAULT 0 COMMENT '跟进优先级（0=普通，1=优先）',
  `rights_annotation` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权益标注（如“优先跟进”“专属折扣提示”）',
  `grade_standard` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分级标准（系统默认+手动微调说明）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '分级创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '分级更新时间',
  PRIMARY KEY (`grade_id`) USING BTREE,
  UNIQUE INDEX `uk_customer_grade`(`customer_id`) USING BTREE COMMENT '一个客户仅一条分级记录',
  CONSTRAINT `fk_grade_customer` FOREIGN KEY (`customer_id`) REFERENCES `crm_customer` (`customer_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户分级与权益表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of crm_customer_grade
-- ----------------------------
INSERT INTO `crm_customer_grade` VALUES (1, 2, 1, 100000.00, 2, 1, '优先跟进+专属客服', '系统默认：成交金额≥8万且合作≥2次', '2026-01-19 15:46:10', NULL);
INSERT INTO `crm_customer_grade` VALUES (2, 3, 2, 300000.00, 5, 1, '专属折扣+优先发货', '系统默认：成交金额≥20万且合作≥5次', '2026-01-19 15:46:10', NULL);
INSERT INTO `crm_customer_grade` VALUES (3, 5, 0, 50000.00, 1, 0, '标准服务', '系统默认：成交金额<8万且合作<2次', '2026-01-19 15:46:10', NULL);

-- ----------------------------
-- Table structure for crm_customer_tag
-- ----------------------------
DROP TABLE IF EXISTS `crm_customer_tag`;
CREATE TABLE `crm_customer_tag`  (
  `tag_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '标签唯一标识ID（自增）',
  `customer_id` int(0) NOT NULL COMMENT '关联客户ID',
  `tag_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标签名称（如“高意向”“价格敏感型”）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '标签添加时间',
  PRIMARY KEY (`tag_id`) USING BTREE,
  INDEX `idx_customer_tag`(`customer_id`, `tag_name`) USING BTREE COMMENT '客户ID+标签名称联合索引，优化筛选',
  CONSTRAINT `fk_tag_customer` FOREIGN KEY (`customer_id`) REFERENCES `crm_customer` (`customer_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户标签表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of crm_customer_tag
-- ----------------------------
INSERT INTO `crm_customer_tag` VALUES (1, 1, '高意向', '2026-01-19 15:46:10');
INSERT INTO `crm_customer_tag` VALUES (2, 1, '线上渠道', '2026-01-19 15:46:10');
INSERT INTO `crm_customer_tag` VALUES (3, 2, '重点客户', '2026-01-19 15:46:10');
INSERT INTO `crm_customer_tag` VALUES (4, 2, '转介绍', '2026-01-19 15:46:10');
INSERT INTO `crm_customer_tag` VALUES (5, 3, '忠诚客户', '2026-01-19 15:46:10');
INSERT INTO `crm_customer_tag` VALUES (6, 3, '高价值', '2026-01-19 15:46:10');
INSERT INTO `crm_customer_tag` VALUES (7, 4, '潜力客户', '2026-01-19 15:46:10');
INSERT INTO `crm_customer_tag` VALUES (8, 4, '价格敏感', '2026-01-19 15:46:10');

-- ----------------------------
-- Table structure for crm_feedback_process
-- ----------------------------
DROP TABLE IF EXISTS `crm_feedback_process`;
CREATE TABLE `crm_feedback_process`  (
  `feedback_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '反馈记录唯一标识ID（自增）',
  `interaction_id` int(0) NOT NULL COMMENT '关联互动记录ID（仅互动类型=3时关联）',
  `customer_id` int(0) NOT NULL COMMENT '关联客户ID',
  `feedback_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '反馈内容',
  `processor_id` int(0) NOT NULL COMMENT '处理人ID（关联销售人员）',
  `process_result` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理结果',
  `customer_satisfaction` tinyint(1) NOT NULL COMMENT '客户满意度（0=不满意，1=一般，2=满意）',
  `process_time` datetime(0) NULL DEFAULT NULL COMMENT '处理时间',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '反馈记录创建时间',
  PRIMARY KEY (`feedback_id`) USING BTREE,
  UNIQUE INDEX `uk_interaction_feedback`(`interaction_id`) USING BTREE COMMENT '一个售后互动仅一条反馈处理记录',
  INDEX `idx_customer_feedback`(`customer_id`) USING BTREE COMMENT '客户ID索引，优化反馈查询',
  INDEX `fk_feedback_salesman`(`processor_id`) USING BTREE,
  CONSTRAINT `fk_feedback_customer` FOREIGN KEY (`customer_id`) REFERENCES `crm_customer` (`customer_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_feedback_interaction` FOREIGN KEY (`interaction_id`) REFERENCES `crm_interaction_record` (`interaction_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_feedback_salesman` FOREIGN KEY (`processor_id`) REFERENCES `sys_salesman` (`salesman_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '售后反馈处理表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of crm_feedback_process
-- ----------------------------
INSERT INTO `crm_feedback_process` VALUES (1, 4, 2, '产品操作疑问：数据导出功能如何使用', 2, '已远程指导客户操作，发送详细教程文档，客户已掌握', 2, '2024-06-13 14:10:00', '2026-01-19 15:46:10');

-- ----------------------------
-- Table structure for crm_follow_record
-- ----------------------------
DROP TABLE IF EXISTS `crm_follow_record`;
CREATE TABLE `crm_follow_record`  (
  `follow_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '跟进记录唯一标识ID（自增）',
  `customer_id` int(0) NOT NULL COMMENT '关联客户ID',
  `follow_salesman_id` int(0) NOT NULL COMMENT '跟进人ID（关联销售人员）',
  `follow_time` datetime(0) NOT NULL COMMENT '跟进时间',
  `follow_method` tinyint(1) NOT NULL COMMENT '跟进方式（0=电话，1=面谈，2=微信，3=邮件）',
  `follow_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '跟进内容、沟通要点',
  `customer_demand` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '客户需求',
  `follow_plan` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '后续计划',
  `follow_status` tinyint(1) NOT NULL COMMENT '跟进状态（0=待跟进，1=跟进中，2=已成交，3=已流失，4=暂停跟进）',
  `loss_reason` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '流失原因（仅跟进状态为3时填写）',
  `reminder_time` datetime(0) NULL DEFAULT NULL COMMENT '跟进提醒时间',
  `attachment_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '附件路径（存储报价单截图、沟通纪要等）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '记录创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '记录更新时间（状态变更时同步）',
  PRIMARY KEY (`follow_id`) USING BTREE,
  INDEX `idx_customer_follow`(`customer_id`) USING BTREE COMMENT '客户ID索引，优化客户跟进记录查询',
  INDEX `idx_follow_salesman_time`(`follow_salesman_id`, `follow_time`) USING BTREE COMMENT '跟进人+时间索引，优化统计查询',
  CONSTRAINT `fk_follow_customer` FOREIGN KEY (`customer_id`) REFERENCES `crm_customer` (`customer_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_follow_salesman` FOREIGN KEY (`follow_salesman_id`) REFERENCES `sys_salesman` (`salesman_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户跟进记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of crm_follow_record
-- ----------------------------
INSERT INTO `crm_follow_record` VALUES (1, 1, 2, '2024-06-10 14:30:00', 1, '客户认可产品功能，对方案细节有疑问，已提供补充说明，约定5日后确认', '需要定制化方案', '5日后跟进方案确认进度', 1, NULL, '2024-06-15 09:00:00', '/attachments/plan_20240610.png', '2026-01-19 15:46:10', NULL);
INSERT INTO `crm_follow_record` VALUES (2, 2, 2, '2024-06-08 10:15:00', 2, '沟通合作细节，客户确认成交，约定下周签订合同', '需要快速交付', '下周跟进合同签订', 2, NULL, NULL, '/attachments/contract_20240608.pdf', '2026-01-19 15:46:10', NULL);
INSERT INTO `crm_follow_record` VALUES (3, 4, 4, '2024-06-09 09:40:00', 0, '介绍产品后客户反馈已选择竞品', '无明确需求', '无后续计划', 3, '竞品吸引', NULL, NULL, '2026-01-19 15:46:10', NULL);
INSERT INTO `crm_follow_record` VALUES (4, 5, 3, '2024-06-11 16:20:00', 3, '发送产品报价单，客户需内部讨论', '希望获得批量采购折扣', '3日后跟进讨论结果', 1, NULL, '2024-06-14 10:00:00', '/attachments/quote_20240611.pdf', '2026-01-19 15:46:10', NULL);

-- ----------------------------
-- Table structure for crm_interaction_record
-- ----------------------------
DROP TABLE IF EXISTS `crm_interaction_record`;
CREATE TABLE `crm_interaction_record`  (
  `interaction_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '互动记录唯一标识ID（自增）',
  `customer_id` int(0) NOT NULL COMMENT '关联客户ID（仅正式/忠诚客户）',
  `interaction_salesman_id` int(0) NOT NULL COMMENT '操作人ID（关联销售人员）',
  `interaction_type` tinyint(1) NOT NULL COMMENT '互动类型（0=节日问候，1=生日祝福，2=活动邀请，3=售后反馈）',
  `interaction_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '互动内容',
  `interaction_time` datetime(0) NOT NULL COMMENT '互动时间',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '记录创建时间',
  PRIMARY KEY (`interaction_id`) USING BTREE,
  INDEX `idx_customer_interaction`(`customer_id`) USING BTREE COMMENT '客户ID索引，优化互动记录查询',
  INDEX `fk_interaction_salesman`(`interaction_salesman_id`) USING BTREE,
  CONSTRAINT `fk_interaction_customer` FOREIGN KEY (`customer_id`) REFERENCES `crm_customer` (`customer_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_interaction_salesman` FOREIGN KEY (`interaction_salesman_id`) REFERENCES `sys_salesman` (`salesman_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户互动记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of crm_interaction_record
-- ----------------------------
INSERT INTO `crm_interaction_record` VALUES (1, 2, 2, 0, '端午节快乐！感谢您的信任与支持，如有任何需求随时联系', '2024-06-10 09:00:00', '2026-01-19 15:46:10');
INSERT INTO `crm_interaction_record` VALUES (2, 3, 3, 1, '孙总生日快乐！祝您事业蒸蒸日上，附赠专属折扣券一张', '2024-06-05 10:30:00', '2026-01-19 15:46:10');
INSERT INTO `crm_interaction_record` VALUES (3, 5, 3, 2, '本公司7月1日举办产品升级发布会，诚邀您参加，现场有专属福利', '2024-06-12 15:00:00', '2026-01-19 15:46:10');
INSERT INTO `crm_interaction_record` VALUES (4, 2, 2, 3, '产品使用过程中遇到数据导出疑问，希望得到指导', '2024-06-13 11:20:00', '2026-01-19 15:46:10');

-- ----------------------------
-- Table structure for sys_operation_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_operation_log`;
CREATE TABLE `sys_operation_log`  (
  `log_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '日志唯一标识ID（自增）',
  `operator_id` int(0) NOT NULL COMMENT '操作人ID（关联销售人员）',
  `operator_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '操作人姓名',
  `operation_module` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '操作模块（如“客户信息管理”“跟进管理”）',
  `operation_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '操作类型（如“新增”“修改”“删除”“查询”）',
  `operation_content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作内容描述',
  `operation_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作IP地址',
  `operation_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '操作时间',
  `operation_status` tinyint(1) NOT NULL COMMENT '操作状态（0=失败，1=成功）',
  PRIMARY KEY (`log_id`) USING BTREE,
  INDEX `idx_operator_time`(`operator_id`, `operation_time`) USING BTREE COMMENT '操作人+时间索引，优化日志查询',
  CONSTRAINT `fk_log_salesman` FOREIGN KEY (`operator_id`) REFERENCES `sys_salesman` (`salesman_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统操作日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_operation_log
-- ----------------------------
INSERT INTO `sys_operation_log` VALUES (1, 2, '李销售', '客户信息管理模块', '新增', '新增潜在客户：赵潜在，来源线上投放', '192.168.1.101', '2026-01-19 15:46:10', 1);
INSERT INTO `sys_operation_log` VALUES (2, 2, '李销售', '客户跟进管理模块', '新增', '添加客户赵潜在的面谈跟进记录，设置5日后提醒', '192.168.1.101', '2026-01-19 15:46:10', 1);
INSERT INTO `sys_operation_log` VALUES (3, 1, '张主管', '基础统计模块', '查询', '查看2024年6月团队跟进转化数据，导出文本列表', '192.168.1.100', '2026-01-19 15:46:10', 1);
INSERT INTO `sys_operation_log` VALUES (4, 3, '王销售', '简易互动记录模块', '修改', '处理客户孙忠诚的产品咨询反馈，标记满意度一般', '192.168.1.102', '2026-01-19 15:46:10', 1);
INSERT INTO `sys_operation_log` VALUES (5, 4, '刘销售', '客户信息管理模块', '修改', '为客户周潜在添加“潜力客户”标签', '192.168.1.103', '2026-01-19 15:46:10', 1);

-- ----------------------------
-- Table structure for sys_salesman
-- ----------------------------
DROP TABLE IF EXISTS `sys_salesman`;
CREATE TABLE `sys_salesman`  (
  `salesman_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '销售人员唯一标识ID（自增）',
  `employee_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '工号（登录账号）',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '加密存储的密码（建议MD5/SHA256加密）',
  `salesman_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '销售人员姓名',
  `department` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所属部门',
  `contact_phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系方式（电话）',
  `role_type` tinyint(1) NOT NULL COMMENT '角色类型（0=销售人员，1=主管）',
  `account_status` tinyint(1) NOT NULL DEFAULT 1 COMMENT '账号状态（0=禁用，1=启用）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '账号创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '账号信息更新时间',
  PRIMARY KEY (`salesman_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售人员信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_salesman
-- ----------------------------
INSERT INTO `sys_salesman` VALUES (1, 'admin001', 'e10adc3949ba59abbe56e057f20f883e', '张主管', '销售部', '13800138000', 1, 1, '2026-01-19 15:45:58', NULL);
INSERT INTO `sys_salesman` VALUES (2, 'sales001', 'e10adc3949ba59abbe56e057f20f883e', '李销售', '销售一部', '13800138001', 0, 1, '2026-01-19 15:45:58', NULL);
INSERT INTO `sys_salesman` VALUES (3, 'sales002', 'e10adc3949ba59abbe56e057f20f883e', '王销售', '销售一部', '13800138002', 0, 1, '2026-01-19 15:45:58', NULL);
INSERT INTO `sys_salesman` VALUES (4, 'sales003', 'e10adc3949ba59abbe56e057f20f883e', '刘销售', '销售二部', '13800138003', 0, 1, '2026-01-19 15:45:58', NULL);
INSERT INTO `sys_salesman` VALUES (5, 'sales004', 'e10adc3949ba59abbe56e057f20f883e', '陈销售', '销售二部', '13800138004', 0, 0, '2026-01-19 15:45:58', NULL);

SET FOREIGN_KEY_CHECKS = 1;
