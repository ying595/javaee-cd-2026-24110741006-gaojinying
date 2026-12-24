-- 实验二：器材台账表 DDL 与测试数据（MySQL 8 / utf8mb4）
DROP DATABASE IF EXISTS javaee_demo;
CREATE DATABASE javaee_demo DEFAULT CHARACTER SET utf8mb4;
USE javaee_demo;

CREATE TABLE equipment (
    id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    code        VARCHAR(32)  NOT NULL UNIQUE COMMENT '器材编号',
    name        VARCHAR(64)  NOT NULL COMMENT '器材名称',
    category    VARCHAR(32)  NOT NULL COMMENT '类别',
    brand       VARCHAR(32)  DEFAULT '' COMMENT '品牌',
    daily_rate  DECIMAL(10,2) NOT NULL COMMENT '日租金',
    deposit     DECIMAL(10,2) DEFAULT 0 COMMENT '押金',
    status      VARCHAR(16)  NOT NULL DEFAULT '可用' COMMENT '状态',
    remark      VARCHAR(255) DEFAULT '' COMMENT '备注',
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='器材台账';

INSERT INTO equipment (code, name, category, brand, daily_rate, deposit, status, remark, created_at) VALUES
('CAM-001', '索尼 FX3 全画幅电影机', '相机机身', '索尼', 480.00, 3000.00, '可用', '含 XLR 手柄', '2026-11-20 09:30:00'),
('CAM-002', '佳能 EOS R5 微单',      '相机机身', '佳能', 260.00, 2000.00, '可用', '8K RAW',     '2026-11-20 09:32:00'),
('LEN-001', '索尼 FE 24-70mm F2.8 GM II', '镜头', '索尼', 180.00, 2000.00, '可用', '人像口播通用', '2026-11-21 14:00:00'),
('LGT-001', '爱图仕 LS 600D 补光灯',   '灯光',   '爱图仕', 120.00, 1200.00, '可用', '含柔光箱', '2026-11-22 10:00:00'),
('AUD-001', '罗德 Wireless GO II 无线麦', '收音', '罗德', 50.00, 600.00,  '可用', '一拖二',    '2026-11-22 10:05:00'),
('LEN-002', '适马 18-35mm F1.8 Art', '镜头', '适马', 90.00, 800.00, '可用', '半画幅大光圈', '2026-11-30 21:22:50');
