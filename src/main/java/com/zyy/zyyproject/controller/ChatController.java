package com.zyy.zyyproject.controller;

import com.zyy.zyyproject.pojo.ChatMessage;
import com.zyy.zyyproject.pojo.ChatSession;
import com.zyy.zyyproject.service.ChatMessageService;
import com.zyy.zyyproject.service.ChatSessionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * AI对话控制器
 * 提供中医药智能问诊的AI对话功能
 */
@RestController
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);

    private final ChatClient chatClient;

    @Autowired
    private ChatSessionService chatSessionService;

    @Autowired
    private ChatMessageService chatMessageService;

    public ChatController(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    /**
     * AI对话接口（GET方式，兼容原有调用）
     * GET /ai/chat?prompt=xxx
     * @param prompt 用户输入的问题
     * @return AI回复内容
     */
    @GetMapping(value = "/ai/chat", produces = "text/plain;charset=utf-8")
    public String chatAI(@RequestParam("prompt") String prompt){
        try {
            return chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();
        } catch (Exception e) {
            logger.error("AI对话接口(GET)调用失败: {}", e.getMessage());
            return getFallbackResponse(prompt);
        }
    }

    /**
     * AI对话接口（POST方式，支持会话管理）
     * POST /ai/chat
     * @param body 请求体，包含prompt（问题）和可选的sessionId（会话ID）
     * @return 包含AI回复和会话信息的结果
     */
    @PostMapping(value = "/ai/chat")
    public ResponseEntity<Map<String, Object>> chatAIWithSession(@RequestBody Map<String, Object> body) {
        Map<String, Object> result = new HashMap<>();

        try {
            String prompt = body.get("prompt").toString();
            Object sessionIdObj = body.get("sessionId");

            // 创建或获取会话
            ChatSession chatSession;
            if (sessionIdObj != null && !sessionIdObj.toString().isEmpty()) {
                try {
                    Long sessionId = Long.parseLong(sessionIdObj.toString());
                    chatSession = chatSessionService.getById(sessionId);
                    if (chatSession == null) {
                        chatSession = chatSessionService.create(null);
                    }
                } catch (NumberFormatException e) {
                    chatSession = chatSessionService.create(null);
                }
            } else {
                chatSession = chatSessionService.create(null);
            }

            // 保存用户消息（消息类型：0-用户消息）
            chatMessageService.create(chatSession.getId(), 0, prompt);

            // 调用AI获取回复
            String aiResponse = chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();

            // 保存AI回复（消息类型：1-AI回复）
            chatMessageService.create(chatSession.getId(), 1, aiResponse);

            result.put("sessionId", chatSession.getId());
            result.put("sessionName", chatSession.getSessionName());
            result.put("response", aiResponse);

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("AI对话接口(POST)调用失败: {}", e.getMessage());
            String prompt = body != null && body.get("prompt") != null ? body.get("prompt").toString() : "";
            result.put("response", getFallbackResponse(prompt));
            return ResponseEntity.ok(result);
        }
    }

    /**
     * 获取中医药智能问诊的模拟回复（当AI服务不可用时的fallback）
     * @param prompt 用户输入的问题
     * @return 模拟的AI回复内容
     */
    private String getFallbackResponse(String prompt) {
        String lowerPrompt = prompt.toLowerCase();
        
        if (lowerPrompt.contains("感冒") || lowerPrompt.contains("发烧") || lowerPrompt.contains("咳嗽")) {
            return "根据您描述的症状，建议如下：";
        }
        
        if (lowerPrompt.contains("失眠") || lowerPrompt.contains("睡眠")) {
            return "针对失眠问题，建议采取以下措施：";
        }
        
        if (lowerPrompt.contains("头痛") || lowerPrompt.contains("头晕")) {
            return "头痛可能由多种原因引起，建议：";
        }
        
        if (lowerPrompt.contains("胃痛") || lowerPrompt.contains("消化不良")) {
            return "消化系统问题建议：";
        }
        
        if (lowerPrompt.contains("疲劳") || lowerPrompt.contains("乏力")) {
            return "感到疲劳乏力时，可以尝试：";
        }
        
        return "感谢您的提问！关于您咨询的中医药问题，建议如下：";
    }
}
