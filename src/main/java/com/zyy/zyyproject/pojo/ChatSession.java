package com.zyy.zyyproject.pojo;

import lombok.Data;

import java.util.Date;

/**
 * 会话实体类
 * 对应数据库表 chat_session
 * 存储用户与AI的对话会话信息
 */
@Data
public class ChatSession {

    /**
     * 会话ID，主键
     */
    private Long id;

    /**
     * 会话名称
     */
    private String sessionName;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

}