-- =============================================
-- 中医药智能问诊系统数据库表结构
-- 创建时间：2026-07-15
-- =============================================

-- ----------------------------
-- 表结构：chat_session（会话表）
-- 存储用户与AI的对话会话信息
-- ----------------------------
CREATE TABLE IF NOT EXISTS chat_session (
    id BIGINT AUTO_INCREMENT COMMENT '会话ID，主键',
    session_name VARCHAR(200) DEFAULT '新会话' COMMENT '会话名称',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会话表-存储用户与AI的对话会话信息';

-- ----------------------------
-- 表结构：chat_message（消息表）
-- 存储会话中的消息记录
-- ----------------------------
CREATE TABLE IF NOT EXISTS chat_message (
    id BIGINT AUTO_INCREMENT COMMENT '消息ID，主键',
    session_id BIGINT NOT NULL COMMENT '会话ID，关联chat_session表',
    message_type TINYINT NOT NULL DEFAULT 0 COMMENT '消息类型：0-用户消息，1-AI回复',
    content TEXT COMMENT '消息内容',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    INDEX idx_session_id (session_id),
    INDEX idx_create_time (create_time),
    INDEX idx_session_id_create_time (session_id, create_time),
    CONSTRAINT fk_message_session FOREIGN KEY (session_id) REFERENCES chat_session(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='消息表-存储会话中的消息记录';