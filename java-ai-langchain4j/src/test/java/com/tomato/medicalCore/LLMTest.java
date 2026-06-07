package com.tomato.medicalCore;


import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LLMTest {

    @Test
    public void testGPTDemo(){
        OpenAiChatModel model = OpenAiChatModel.builder()
                .baseUrl("http://langchain4j.dev/demo/openai/v1")
                .apiKey("demo")
                .modelName("gpt-4o-mini")
                .build();

        String chat = model.chat("你是谁啊，你是什么大模型");
        System.out.println(chat);
    }


    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Test
    public void testSpringboot(){
        String chat = openAiChatModel.chat("你是什么大模型");
        System.out.println(chat);
    }


    @Autowired
    private OllamaChatModel ollamaChatModel;
    @Test
    public  void  testOllama(){
        String chat = ollamaChatModel.chat("你是谁");
        System.out.println(chat);
    }


    @Autowired
    private QwenChatModel qwenChatModel;
    @Test
    public void testDashScopeQwen() {
//向模型提问
        String answer = qwenChatModel.chat("你好");
//输出结果
        System.out.println(answer);
    }
}
