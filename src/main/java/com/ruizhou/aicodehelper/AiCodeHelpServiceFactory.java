package com.ruizhou.aicodehelper;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiCodeHelpServiceFactory {
    @Resource
    private ChatModel qwenChatModel;

//    @Resource
//    private ContentRetriever contentRetriever;

    @Bean
    public AICodeHelpService getAiCodeHelpService() {
        return AiServices.create(AICodeHelpService.class, qwenChatModel);
    }

    @Bean
    public AICodeHelpService aiCodeHelpService() {
        MessageWindowChatMemory messageWindowChatMemory = MessageWindowChatMemory.withMaxMessages(10);
        AICodeHelpService builder = AiServices.builder(AICodeHelpService.class).chatModel(qwenChatModel)
                .chatMemory(messageWindowChatMemory).build();
        return builder;

    }
}
