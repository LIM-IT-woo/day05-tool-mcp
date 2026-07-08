package com.study.day05toolmcp.controller;

import com.study.day05toolmcp.service.ChatService;
import com.study.day05toolmcp.service.ToolChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {
    private final ChatService chatService;
    private final ToolChatService toolChatService;

    public AiController(ChatService chatService, ToolChatService toolChatService) {
        this.chatService = chatService;
        this.toolChatService = toolChatService;
    }

    @GetMapping("/api/ask")
    public String ask(@RequestParam String question) {
        return chatService.ask(question);
    }

    @GetMapping("/api/tool/datetime")
    public String toolDatetime(@RequestParam String question) {
        return toolChatService.ask(question);
    }

    @GetMapping("/api/tool/customer")
    public String toolCustomer(@RequestParam String question) {
        return toolChatService.toolCustomer(question);
    }

    @GetMapping("/api/tool/company")
    public String toolRule(@RequestParam String question) {
        return toolChatService.toolCompany(question);
    }

    @GetMapping("/api/tool/chat")
    public String toolChat(@RequestParam String question) {
        return toolChatService.chat(question);
    }
}
