package com.tomato.medicalCore;

import com.tomato.medicalCore.assistant.Assistant;
import com.tomato.medicalCore.assistant.MemoryChatAssistant;
import com.tomato.medicalCore.assistant.SeparateChatAssistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

import static dev.langchain4j.service.UserMessage.*;

@SpringBootTest
public class ChatMemoryTest {

    @Autowired
    private Assistant assistant;

    @Test
    public void testChatMemory(){


        String answer1 = assistant.chat("我是环环");
        System.out.println(answer1);
        String answer2 = assistant.chat("我是谁");
        System.out.println(answer2);
    }

    @Autowired
    private QwenChatModel qwenChatModel;
    @Test
    public void testChatMemory2() {
//第一轮对话
        UserMessage userMessage1 = UserMessage.userMessage("我是环环");
        ChatResponse chatResponse1 = qwenChatModel.chat(userMessage1);
                AiMessage aiMessage1 = chatResponse1.aiMessage();
//输出大语言模型的回复
        System.out.println(aiMessage1.text());
//第二轮对话
        UserMessage userMessage2 = UserMessage.userMessage("你知道我是谁吗");
        ChatResponse chatResponse2 = qwenChatModel.chat(Arrays.asList(userMessage1,
                aiMessage1, userMessage2));
        AiMessage aiMessage2 = chatResponse2.aiMessage();
//输出大语言模型的回复
        System.out.println(aiMessage2.text());
    }


    @Test
    public  void  testchatMemory3(){

        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        Assistant assistant = (Assistant) AiServices
               .builder(Assistant.class)
               .chatLanguageModel(qwenChatModel)
               .chatMemory(chatMemory)
                .build();
        String chat1 = assistant.chat("我是阿宽");
        System.out.println(chat1);
        String chat2 = assistant.chat("我是谁");
        System.out.println(chat2);

    }



    @Autowired
    private MemoryChatAssistant memoryChatAssistant;
    @Test
    public  void  testchatMemory4(){

        String chat1 = memoryChatAssistant.chat("我是sb阿宽");
        System.out.println(chat1);
        String chat2 = memoryChatAssistant.chat("我是谁");
        System.out.println(chat2);

    }



    @Autowired
    private SeparateChatAssistant separateChatAssistant;
    @Test
    public  void  testchatMemory5(){

        String chat1 = separateChatAssistant.chat(1,"我是阿宽");
        System.out.println(chat1);
        String chat2 = separateChatAssistant.chat(1,"我是谁");
        System.out.println(chat2);

        String chat3 = separateChatAssistant.chat(2,"我是谁");
        System.out.println(chat3);

    }

}

