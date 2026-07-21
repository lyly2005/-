package com.zyy.zyyproject.controller;

import com.zyy.zyyproject.pojo.ChatMessage;
import com.zyy.zyyproject.pojo.ChatSession;
import com.zyy.zyyproject.service.ChatMessageService;
import com.zyy.zyyproject.service.ChatSessionService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 会话控制器
 * 提供会话和消息相关的REST API接口
 */
@RestController
@RequestMapping("/chat")
public class ChatSessionController {

    @Autowired
    private ChatSessionService chatSessionService;

    @Autowired
    private ChatMessageService chatMessageService;

    /**
     * 获取所有会话列表
     * GET /chat/sessions
     * @return 会话列表
     */
    @GetMapping("/sessions")
    public List<ChatSession> getAllSessions() {
        return chatSessionService.getAll();
    }

    /**
     * 根据ID获取会话详情
     * GET /chat/sessions/{id}
     * @param id 会话ID
     * @return 会话对象
     */
    @GetMapping("/sessions/{id}")
    public ChatSession getSessionById(@PathVariable Long id) {
        return chatSessionService.getById(id);
    }


    @PostMapping("/sessions")
    public ChatSession createSession(@RequestBody(required = false) Map<String, String> body) {
        String sessionName = body != null ? body.get("sessionName") : null;
        return chatSessionService.create(sessionName);
    }

    /**
     * 更新会话信息
     * PUT /chat/sessions/{id}
     * @param id 会话ID
     * @param body 请求体
     * @return 更新后的会话对象
     */
    @PutMapping("/sessions/{id}")
    public ChatSession updateSession(@PathVariable Long id, @RequestBody Map<String, String> body) {
        ChatSession chatSession = new ChatSession();
        chatSession.setId(id);
        chatSession.setSessionName(body.get("sessionName"));
        return chatSessionService.update(chatSession);
    }

    /**
     * 删除会话
     * DELETE /chat/sessions/{id}
     * @param id 会话ID
     * @return 删除结果
     */
    @DeleteMapping("/sessions/{id}")
    public Map<String, Object> deleteSession(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = chatSessionService.deleteById(id);
        result.put("success", success);
        result.put("message", success ? "删除成功" : "删除失败");
        return result;
    }

    /**
     * 获取会话的所有消息
     * GET /chat/sessions/{id}/messages
     * @param id 会话ID
     * @return 消息列表
     */
    @GetMapping("/sessions/{id}/messages")
    public List<ChatMessage> getMessagesBySessionId(@PathVariable Long id) {
        return chatMessageService.getBySessionId(id);
    }

    /**
     * 创建消息
     * POST /chat/messages
     * @param body 请求体
     * @return 创建的消息对象
     */
    @PostMapping("/messages")
    public ChatMessage createMessage(@RequestBody Map<String, Object> body) {
        Long sessionId = Long.parseLong(body.get("sessionId").toString());
        Integer messageType = Integer.parseInt(body.get("messageType").toString());
        String content = body.get("content").toString();
        return chatMessageService.create(sessionId, messageType, content);
    }

    /**
     * 导出会话对话记录为TXT文件
     * GET /chat/sessions/{id}/export
     * @param id 会话ID
     * @param response HTTP响应
     */
    @GetMapping("/sessions/{id}/export")
    public void exportSession(@PathVariable Long id, HttpServletResponse response) throws IOException {
        ChatSession session = chatSessionService.getById(id);
        List<ChatMessage> messages = chatMessageService.getBySessionId(id);

        StringBuilder sb = new StringBuilder();
        sb.append("════════════════════════════════════════════\n");
        sb.append("  AI中医药智能问诊 - 对话记录\n");
        sb.append("════════════════════════════════════════════\n\n");
        if (session != null) {
            sb.append("会话名称：").append(session.getSessionName()).append("\n");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            sb.append("创建时间：").append(sdf.format(session.getCreateTime())).append("\n");
        }
        sb.append("导出时间：").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n");
        sb.append("────────────────────────────────────────────\n\n");

        if (messages != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            for (ChatMessage msg : messages) {
                String role = msg.getMessageType() == 0 ? "【问】" : "【答】";
                String time = sdf.format(msg.getCreateTime());
                sb.append(role).append(" (").append(time).append(")\n");
                sb.append(msg.getContent()).append("\n\n");
            }
        }

        sb.append("────────────────────────────────────────────\n");
        sb.append("  AI中医药智能问诊系统\n");
        sb.append("  本记录仅供参考，不构成诊断建议\n");
        sb.append("════════════════════════════════════════════\n");

        String fileName = "问诊记录_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".txt";
        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replaceAll("\\+", "%20");

        response.setContentType("text/plain;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + encodedFileName);

        try (OutputStream os = response.getOutputStream()) {
            os.write(sb.toString().getBytes(StandardCharsets.UTF_8));
            os.flush();
        }
    }
}