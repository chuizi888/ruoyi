package com.ruoyi.web.util;

/**
 * @author myy on 2025/6/16
 */
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class ChatUtil {
    private static ChatModel model ;

    static{
        model = OpenAiChatModel.builder()
                .baseUrl("https://api.deepseek.com")
                .apiKey("sk-7ac127c95136462892b78ff1695126ca")
                .modelName("deepseek-chat")
                .build();
    }

    /**
     * 获取AiService代理对象
     * @param clazz
     * @return
     * @param <T>
     */
    public static <T> T getService(Class<T> clazz){
        return AiServices.create(clazz, model);
    }
}
