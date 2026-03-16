package com.madhu.SpringAIProject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ApiController {

    private static final Logger log = LoggerFactory.getLogger(ApiController.class);
    private ChatClient chatClient;
    private ChatMemory chatMemory = MessageWindowChatMemory.builder().build();

    public ApiController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    @GetMapping("/api/{message}")
    private String getResponse(@PathVariable String message){
        ChatResponse response = chatClient.prompt(message)
                .call()
                .chatResponse();
        int metadata = response.getMetadata().getUsage().getTotalTokens();
        System.out.println("total tokens used:" + metadata);
        System.out.println("model using:" +response.getMetadata().getModel());

        String answer = response.getResult().getOutput().getText();
        return answer;
    }


}
