package com.zyy.zyyproject.service;

import com.zyy.zyyproject.pojo.ChatSession;

import java.util.List;

/**
 * 会话服务接口
 * 提供会话相关的业务逻辑处理
 */
public interface ChatSessionService {

    /**
     * 根据ID查询会话
     * @param id 会话ID
     * @return 会话对象
     */
    ChatSession getById(Long id);

    /**
     * 查询所有会话
     * @return 会话列表
     */
    List<ChatSession> getAll();

    /**
     * 创建会话
     * @param sessionName 会话名称
     * @return 创建的会话对象
     */
    ChatSession create(String sessionName);

    /**
     * 更新会话
     * @param chatSession 会话对象
     * @return 更新后的会话对象
     */
    ChatSession update(ChatSession chatSession);

    /**
     * 删除会话
     * @param id 会话ID
     * @return 是否删除成功
     */
    boolean deleteById(Long id);

}