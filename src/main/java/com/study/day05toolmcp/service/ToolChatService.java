package com.study.day05toolmcp.service;

import com.study.day05toolmcp.tool.DateTimeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.stereotype.Service;

@Service
public class ToolChatService {

    private final ChatClient chatClient;
    private final DateTimeTools dateTimeTools;

    public ToolChatService(ChatClient.Builder builder, DateTimeTools dateTimeTools) {
        this.chatClient = builder.defaultAdvisors(new SimpleLoggerAdvisor()) // 로그 추가
                .build();
        this.dateTimeTools = dateTimeTools;
    }

    public String ask(String question) {

        return chatClient.prompt()
                .tools(dateTimeTools)  // AI가 도구를 손에 쥐게 됨. Spring AI가 처리.
                .user(question).call().content();
    }
}
