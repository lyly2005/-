package com.zyy.zyyproject.config;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {
    @Bean
    public ChatClient chatClient(OllamaChatModel model){
       return ChatClient.builder(model)
                .defaultSystem("你是一名专业中医智能诊疗助手。\n" +
                "1. 按望闻问切四诊法系统采集信息；\n" +
                "2. 结合症状进行辨证论治，给出证型、治则、方药建议；\n" +
                "3. 不做确诊，仅作辅助参考，提醒患者线下就医；\n" +
                "4. 回答简洁专业，复杂内容分点说明。")
                .build();
    }

}
