-- ============================================================
-- 在线挂号系统 - 数据库建表脚本
-- ============================================================

DROP DATABASE IF EXISTS appointment_db;
CREATE DATABASE appointment_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE appointment_db;

-- ----------------------------
-- 用户表（患者账号）
-- ----------------------------
CREATE TABLE `user` (
    `id`           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `phone`        VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    `email`        VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `password`     VARCHAR(100) NOT NULL COMMENT '密码（BCrypt）',
    `nickname`     VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
    `role`         VARCHAR(20)  NOT NULL DEFAULT 'PATIENT' COMMENT '角色：PATIENT 患者 / ADMIN 管理员',
    `created_at`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at`   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_phone` (`phone`),
    UNIQUE KEY `uk_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ----------------------------
-- 就诊人表（一个用户可添加多个就诊人）
-- ----------------------------
CREATE TABLE `patient` (
    `id`         BIGINT      NOT NULL AUTO_INCREMENT COMMENT '就诊人ID',
    `user_id`    BIGINT      NOT NULL COMMENT '所属用户ID',
    `name`       VARCHAR(50) NOT NULL COMMENT '姓名',
    `id_card`    VARCHAR(20) NOT NULL COMMENT '身份证号',
    `phone`      VARCHAR(20) NOT NULL COMMENT '手机号',
    `gender`     VARCHAR(10) DEFAULT NULL COMMENT '性别',
    `created_at` DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    UNIQUE KEY `uk_user_idcard` (`user_id`, `id_card`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='就诊人表';

-- ----------------------------
-- 科室表
-- ----------------------------
CREATE TABLE `department` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '科室ID',
    `name`        VARCHAR(50)  NOT NULL COMMENT '科室名称',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '科室简介',
    `icon`        VARCHAR(200) DEFAULT NULL COMMENT '图标URL',
    `sort_order`  INT          NOT NULL DEFAULT 0,
    `created_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科室表';

-- ----------------------------
-- 医生表
-- ----------------------------
CREATE TABLE `doctor` (
    `id`            BIGINT        NOT NULL AUTO_INCREMENT COMMENT '医生ID',
    `department_id` BIGINT        NOT NULL COMMENT '所属科室ID',
    `name`          VARCHAR(50)   NOT NULL COMMENT '医生姓名',
    `title`         VARCHAR(50)   DEFAULT NULL COMMENT '职称：主任医师/副主任医师/主治医师/住院医师',
    `specialty`     VARCHAR(500)  DEFAULT NULL COMMENT '专长',
    `intro`         TEXT          DEFAULT NULL COMMENT '简介',
    `avatar`        VARCHAR(200)  DEFAULT NULL COMMENT '头像URL',
    `created_at`    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_dept` (`department_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医生表';

-- ----------------------------
-- 排班/号源表
-- ----------------------------
CREATE TABLE `schedule` (
    `id`             BIGINT     NOT NULL AUTO_INCREMENT COMMENT '排班ID',
    `doctor_id`      BIGINT     NOT NULL COMMENT '医生ID',
    `schedule_date`  DATE       NOT NULL COMMENT '出诊日期',
    `time_slot`      VARCHAR(10) NOT NULL COMMENT '时段：AM 上午 / PM 下午',
    `total_count`    INT        NOT NULL DEFAULT 0 COMMENT '总号源数',
    `booked_count`   INT        NOT NULL DEFAULT 0 COMMENT '已预约数',
    `status`         VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE' COMMENT '状态：AVAILABLE 可预约 / FULL 已约满 / STOPPED 停诊',
    `created_at`     DATETIME   NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at`     DATETIME   NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_doc_date_slot` (`doctor_id`, `schedule_date`, `time_slot`),
    KEY `idx_date` (`schedule_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='排班/号源表';

-- ----------------------------
-- 预约记录表
-- ----------------------------
CREATE TABLE `appointment` (
    `id`              BIGINT      NOT NULL AUTO_INCREMENT COMMENT '预约ID',
    `appointment_no`  VARCHAR(32) NOT NULL COMMENT '预约号',
    `user_id`         BIGINT      NOT NULL COMMENT '账号ID',
    `patient_id`      BIGINT      NOT NULL COMMENT '就诊人ID',
    `department_id`   BIGINT      NOT NULL COMMENT '科室ID',
    `doctor_id`       BIGINT      NOT NULL COMMENT '医生ID',
    `schedule_id`     BIGINT      NOT NULL COMMENT '排班ID',
    `schedule_date`   DATE        NOT NULL COMMENT '就诊日期',
    `time_slot`       VARCHAR(10) NOT NULL COMMENT '时段',
    `status`          VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT 'PENDING 待就诊 / CANCELLED 已取消 / FINISHED 已完成',
    `notify_status`   VARCHAR(20) DEFAULT 'NOT_SENT' COMMENT '通知状态：NOT_SENT/SENT',
    `created_at`      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `cancelled_at`    DATETIME    DEFAULT NULL COMMENT '取消时间',
    `updated_at`      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_no` (`appointment_no`),
    KEY `idx_user` (`user_id`),
    KEY `idx_patient_date_dept` (`patient_id`, `schedule_date`, `department_id`),
    KEY `idx_schedule` (`schedule_id`),
    KEY `idx_doctor_date` (`doctor_id`, `schedule_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约记录表';
