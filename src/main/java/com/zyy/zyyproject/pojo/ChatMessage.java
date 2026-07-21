package com.zyy.zyyproject.pojo;

import lombok.Data;

import java.util.Date;

/**
 * 消息实体类
 * 对应数据库表 chat_message
 * 存储会话中的消息记录
 */
@Data
public class ChatMessage {

    /**
     * 消息ID，主键
     */
    private Long id;

    /**
     * 会话ID，关联chat_session表
     */
    private Long sessionId;

    /**
     * 消息类型：0-用户消息，1-AI回复
     */
    private Integer messageType;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 创建时间
     */
    private Date createTime;

}