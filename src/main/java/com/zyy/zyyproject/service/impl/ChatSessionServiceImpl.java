package com.zyy.zyyproject.service.impl;

import com.zyy.zyyproject.mapper.ChatMessageMapper;
import com.zyy.zyyproject.mapper.ChatSessionMapper;
import com.zyy.zyyproject.pojo.ChatSession;
import com.zyy.zyyproject.service.ChatSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 会话服务实现类
 * 实现会话相关的业务逻辑处理
 */
@Service
public class ChatSessionServiceImpl implements ChatSessionService {

    @Autowired
    private ChatSessionMapper chatSessionMapper;

    @Override
    public ChatSession getById(Long id) {
        return chatSessionMapper.selectById(id);
    }

    @Override
    public List<ChatSession> getAll() {
        return chatSessionMapper.selectAll();
    }

    @Override
    public ChatSession create(String sessionName) {
        ChatSession chatSession = new ChatSession();
        chatSession.setSessionName(sessionName != null && !sessionName.trim().isEmpty() ? sessionName : "新会话");
        Date now = new Date();
        chatSession.setCreateTime(now);
        chatSession.setUpdateTime(now);
        chatSessionMapper.insert(chatSession);
        return chatSession;
    }

    @Override
    public ChatSession update(ChatSession chatSession) {
        if (chatSession.getId() == null) {
            return null;
        }
        chatSession.setUpdateTime(new Date());
        chatSessionMapper.update(chatSession);
        return chatSession;
    }

    @Autowired
    private ChatMessageMapper chatMessageMapper;

    @Override
    public boolean deleteById(Long id) {
        chatMessageMapper.deleteBySessionId(id);
        int result = chatSessionMapper.deleteById(id);
        return result > 0;
    }

}