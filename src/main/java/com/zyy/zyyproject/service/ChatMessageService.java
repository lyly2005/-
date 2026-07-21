package com.zyy.zyyproject.service;

import com.zyy.zyyproject.pojo.ChatMessage;

import java.util.List;

/**
 * 消息服务接口
 * 提供消息相关的业务逻辑处理
 */
public interface ChatMessageService {

    /**
     * 根据ID查询消息
     * @param id 消息ID
     * @return 消息对象
     */
    ChatMessage getById(Long id);

    /**
     * 根据会话ID查询所有消息
     * @param sessionId 会话ID
     * @return 消息列表
     */
    List<ChatMessage> getBySessionId(Long sessionId);

    /**
     * 查询所有消息
     * @return 消息列表
     */
    List<ChatMessage> getAll();

    /**
     * 创建消息
     * @param sessionId 会话ID
     * @param messageType 消息类型：0-用户消息，1-AI回复
     * @param content 消息内容
     * @return 创建的消息对象
     */
    ChatMessage create(Long sessionId, Integer messageType, String content);

    /**
     * 更新消息
     * @param chatMessage 消息对象
     * @return 更新后的消息对象
     */
    ChatMessage update(ChatMessage chatMessage);

    /**
     * 删除消息
     * @param id 消息ID
     * @return 是否删除成功
     */
    boolean deleteById(Long id);

    /**
     * 根据会话ID删除所有消息
     * @param sessionId 会话ID
     * @return 是否删除成功
     */
    boolean deleteBySessionId(Long sessionId);

}