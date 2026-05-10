-- ============================================================
-- 在线挂号系统 - 初始化数据
-- ============================================================
USE appointment_db;

-- ----------------------------
-- 管理员账号 + 测试患者账号
-- 密码均为 123456 （BCrypt 加密）
-- ----------------------------
INSERT INTO `user` (`phone`, `email`, `password`, `nickname`, `role`) VALUES
('13800000000', 'admin@hospital.com', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '管理员', 'ADMIN'),
('13900000001', 'patient1@example.com', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '张三', 'PATIENT'),
('13900000002', 'patient2@example.com', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '李四', 'PATIENT');

-- ----------------------------
-- 就诊人
-- ----------------------------
INSERT INTO `patient` (`user_id`, `name`, `id_card`, `phone`, `gender`) VALUES
(2, '张三', '110101199001011234', '13900000001', '男'),
(2, '张小明', '110101201501015678', '13900000001', '男'),
(3, '李四', '110102198805056789', '13900000002', '女');

-- ----------------------------
-- 科室
-- ----------------------------
INSERT INTO `department` (`id`, `name`, `description`, `sort_order`) VALUES
(1, '内科', '诊治呼吸、消化、心血管、内分泌等内科疾病', 1),
(2, '外科', '处理普通外科、骨科、泌尿外科等手术与诊疗', 2),
(3, '儿科', '专门负责0-14岁儿童常见病、多发病的诊治', 3),
(4, '妇产科', '提供妇科疾病诊治、产前检查、分娩等服务', 4),
(5, '眼科', '眼部疾病诊断、视力检查、眼底检查与手术', 5);

-- ----------------------------
-- 医生
-- ----------------------------
INSERT INTO `doctor` (`id`, `department_id`, `name`, `title`, `specialty`, `intro`) VALUES
(1, 1, '王伟', '主任医师', '心血管内科、高血压、冠心病', '从医30年，擅长各类心血管疾病的诊断与治疗。'),
(2, 1, '李娜', '副主任医师', '消化内科、胃肠疾病', '消化系统疾病诊治，胃镜检查经验丰富。'),
(3, 1, '陈强', '主治医师', '呼吸内科、慢性咳嗽', '擅长呼吸系统疾病及哮喘治疗。'),

(4, 2, '刘建国', '主任医师', '普外科、肝胆胰疾病', '从事外科临床工作25年，腹腔镜手术专家。'),
(5, 2, '赵敏', '副主任医师', '骨科、关节置换', '关节置换及创伤骨科手术经验丰富。'),

(6, 3, '孙丽', '主任医师', '儿童呼吸系统疾病', '擅长儿童肺炎、哮喘等呼吸系统疾病。'),
(7, 3, '周洋', '主治医师', '新生儿、儿童保健', '新生儿常见疾病诊治及儿童保健。'),

(8, 4, '吴芳', '主任医师', '妇科肿瘤、产科', '从医28年，擅长高危产科及妇科疾病。'),
(9, 4, '郑丽华', '副主任医师', '不孕不育、月经病', '生殖内分泌方向专家。'),

(10, 5, '马强', '主任医师', '白内障、青光眼', '白内障人工晶体植入手术专家。'),
(11, 5, '冯雪', '主治医师', '近视、屈光不正', '青少年近视防控及屈光检查。');

-- ----------------------------
-- 排班数据：未来7天每位医生上午+下午
-- 注：此处使用存储过程动态生成
-- ----------------------------
DELIMITER $$
DROP PROCEDURE IF EXISTS gen_schedules$$
CREATE PROCEDURE gen_schedules()
BEGIN
    DECLARE i INT DEFAULT 0;
    DECLARE d INT;
    DECLARE doc_count INT;
    SELECT COUNT(*) INTO doc_count FROM doctor;
    WHILE i < 7 DO
        SET d = 1;
        WHILE d <= doc_count DO
            INSERT INTO schedule(doctor_id, schedule_date, time_slot, total_count, booked_count, status)
            VALUES (d, DATE_ADD(CURDATE(), INTERVAL i DAY), 'AM', 12, 0, 'AVAILABLE');
            INSERT INTO schedule(doctor_id, schedule_date, time_slot, total_count, booked_count, status)
            VALUES (d, DATE_ADD(CURDATE(), INTERVAL i DAY), 'PM', 12, 0, 'AVAILABLE');
            SET d = d + 1;
        END WHILE;
        SET i = i + 1;
    END WHILE;
END$$
DELIMITER ;

CALL gen_schedules();
DROP PROCEDURE gen_schedules;
