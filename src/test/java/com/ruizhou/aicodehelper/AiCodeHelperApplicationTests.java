package com.ruizhou.aicodehelper;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.rag.content.Content;
import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class AiCodeHelperApplicationTests {
    @Resource
    private AiCodeHelper aiCodeHelper;


    @Resource
    private AICodeHelpService aiCodeHelpService;
    @Test
    void contextLoads() {
        aiCodeHelper.chat("你好");
    }

    @Test
    void test() {
        UserMessage userMessage = UserMessage.from(
                TextContent.from("描述图片"),
                ImageContent.from("https://www.codefather.cn/logo.png")
        );
        aiCodeHelper.chatWithMessage(userMessage);
    }
    @Test
    void test2() {
        String result = aiCodeHelpService.chat("你好");
        System.out.println(result);
    }
    @Test
    void test3() {
        String chatted = aiCodeHelpService.chat("你好，我是周睿");
        System.out.println(chatted);
        String chatted1 = aiCodeHelpService.chat("你好，我是谁");
        System.out.println(chatted1);
    }

    @Test
    void test4() {
        AICodeHelpService.Report report = aiCodeHelpService.chatForReport("请帮我制定学习计划");
        System.out.println(report);
    }

    @Test
    void test5() {
        Result<String> stringResult = aiCodeHelpService.chatWithTag("怎么进行升职");
        String content = stringResult.content();
        List<Content> sources = stringResult.sources();
        System.out.println(content);
        System.out.println(sources);
    }
}
