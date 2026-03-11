package com.ruizhou.aicodehelper.model;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.listener.ChatModelListener;
import jakarta.annotation.Resource;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import static dev.langchain4j.model.chat.request.ResponseFormatType.JSON;

@Configuration
@ConfigurationProperties(prefix = "langchain4j.community.dashscope.chat-model")
public class QwenChatModelConfig {
    @Value("${langchain4j.community.dashscope.chat-model.model-name}")
    private String modelName;
    @Value("${langchain4j.community.dashscope.chat-model.api-key}")
    private String apiKey;

    @Resource
    private ChatModelListener chatModelListener;


    @Bean
    public ChatModel myQwenChatModel() {
        /**
         ResponseFormat responseFormat = ResponseFormat.builder()
         .type(JSON)
         .jsonSchema(JsonSchema.builder()
         .name("Person")
         .rootElement(JsonObjectSchema.builder()
         .addStringProperty("name")
         .addIntegerProperty("age")
         .addNumberProperty("height")
         .addBooleanProperty("married")
         .required("name", "age", "height", "married")
         .build())
         .build())
         .build();**/
        return QwenChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .listeners(List.of(chatModelListener))
                .build();
    }
}
