-- 创建数据库
CREATE DATABASE IF NOT EXISTS fanqie DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE fanqie;

SET NAMES utf8mb4;

-- 删除旧表（如存在）
DROP TABLE IF EXISTS appointment;

-- 预约挂号表
CREATE TABLE IF NOT EXISTS fanqie (
    id           BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    username     VARCHAR(64)  NOT NULL COMMENT '患者姓名',
    id_card      VARCHAR(32)  NOT NULL COMMENT '身份证号',
    department   VARCHAR(128) NOT NULL COMMENT '预约科室',
    `date`       VARCHAR(16)  NOT NULL COMMENT '预约日期 YYYY-MM-DD',
    `time`       VARCHAR(16)  NOT NULL COMMENT '预约时段：上午/下午',
    doctor_name  VARCHAR(64)  DEFAULT NULL COMMENT '预约医生（可选）'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约挂号记录';

-- 示例数据
INSERT INTO fanqie (username, id_card, department, `date`, `time`, doctor_name) VALUES
('张三', '110101199001011234', '内科', '2025-04-14', '上午', '李医生'),
('李四', '110101199002022345', '神经内科', '2025-04-15', '下午', '王医生'),
('王五', '110101199003033456', '消化内科', '2025-04-16', '上午', NULL);
