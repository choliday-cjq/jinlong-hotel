-- 创建数据库
CREATE DATABASE IF NOT EXISTS jinlong_hotel
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE jinlong_hotel;

-- 宴会预定表
CREATE TABLE IF NOT EXISTS banquet_booking (
  id INT PRIMARY KEY AUTO_INCREMENT,
  guest_name VARCHAR(50) NOT NULL COMMENT '客人姓名',
  phone VARCHAR(20) NOT NULL COMMENT '手机号',
  banquet_type VARCHAR(20) NOT NULL COMMENT '宴会类型: 婚宴/商务宴/生日宴/其他',
  people_count INT COMMENT '预计人数',
  expected_date DATE COMMENT '期望日期',
  preferred_brands VARCHAR(200) COMMENT '意向品牌, 逗号分隔',
  notes TEXT COMMENT '备注信息',
  status VARCHAR(20) DEFAULT '待处理' COMMENT '状态: 待处理/已联系/已确认/已取消',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='宴会预定表';

-- 管理员表
CREATE TABLE IF NOT EXISTS admin_user (
  id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
  password VARCHAR(100) NOT NULL COMMENT '密码 BCrypt加密',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- 插入默认管理员 admin / 123456 (MD5加密)
INSERT INTO admin_user (username, password) VALUES
  ('admin', 'e10adc3949ba59abbe56e057f20f883e')
ON DUPLICATE KEY UPDATE username = username;
