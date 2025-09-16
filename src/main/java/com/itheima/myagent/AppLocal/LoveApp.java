package com.itheima.myagent.AppLocal;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Component;

import static com.itheima.myagent.Config.ChatClientConfig.MY_PROMPT;
import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY;
import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_RETRIEVE_SIZE_KEY;

@Component
@Slf4j
public class LoveApp {
    private final ChatClient chatClient;

    public LoveApp(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String doChat(String string,String chatId)
    {
        ChatResponse chatResponse = chatClient
                .prompt().user(string)
                .advisors(advisor -> advisor.param(CHAT_MEMORY_CONVERSATION_ID_KEY, chatId)
                .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 10))
                .call().chatResponse();
        return chatResponse.getResult().getOutput().getText();
    }

    /**
     * 结构化输出
     *
     * @param string
     * @param chatId
     * @return
     */

    public ChatClient.CallResponseSpec doChatWithReport(String string, String chatId)
    {
        return chatClient
                .prompt().user(string)
                 .system(MY_PROMPT)
                .advisors(advisor -> advisor.param(CHAT_MEMORY_CONVERSATION_ID_KEY, chatId)
                        .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 10))
                .call();

    }
}
