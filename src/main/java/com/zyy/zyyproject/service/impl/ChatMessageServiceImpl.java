package com.zyy.zyyproject.service.impl;

import com.zyy.zyyproject.mapper.ChatMessageMapper;
import com.zyy.zyyproject.pojo.ChatMessage;
import com.zyy.zyyproject.service.ChatMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 消息服务实现类
 * 实现消息相关的业务逻辑处理
 */
@Service
public class ChatMessageServiceImpl implements ChatMessageService {

    @Autowired
    private ChatMessageMapper chatMessageMapper;

    @Override
    public ChatMessage getById(Long id) {
        return chatMessageMapper.selectById(id);
    }

    @Override
    public List<ChatMessage> getBySessionId(Long sessionId) {
        return chatMessageMapper.selectBySessionId(sessionId);
    }

    @Override
    public List<ChatMessage> getAll() {
        return chatMessageMapper.selectAll();
    }

    @Override
    public ChatMessage create(Long sessionId, Integer messageType, String content) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setSessionId(sessionId);
        chatMessage.setMessageType(messageType);
        chatMessage.setContent(content);
        chatMessage.setCreateTime(new Date());
        chatMessageMapper.insert(chatMessage);
        return chatMessage;
    }

    @Override
    public ChatMessage update(ChatMessage chatMessage) {
        if (chatMessage.getId() == null) {
            return null;
        }
        chatMessage.setCreateTime(new Date());
        chatMessageMapper.update(chatMessage);
        return chatMessage;
    }

    @Override
    public boolean deleteById(Long id) {
        int result = chatMessageMapper.deleteById(id);
        return result > 0;
    }

    @Override
    public boolean deleteBySessionId(Long sessionId) {
        int result = chatMessageMapper.deleteBySessionId(sessionId);
        return result >= 0;
    }

}