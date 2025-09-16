package com.itheima.myagent.ChatMemory;

import com.alibaba.fastjson.parser.ParserConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itheima.myagent.Mapper.ChatMapper;
import com.itheima.myagent.modal.entity.Chat;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.MessageType;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
@Component
@Slf4j
public class mysqlChatMemory implements ChatMemory {

    private final ChatMapper chatMapper;

    public mysqlChatMemory(ChatMapper chatMapper) {
        this.chatMapper = chatMapper;
    }

    @Override
    public void add(String conversationId, List<Message> messages) {
        for(Message message:messages){
            Chat chat = new Chat();
            chat.setCreateTime(new Date());
            chat.setConversationId(conversationId);
            chat.setClassName(message.getMessageType().getValue());

            chat.setMessage(message.getText());
            chatMapper.insert(chat);
        }
    }

    @Override
    public List<Message> get(String conversationId, int lastN) {
        // 使用LambdaQueryWrapper实现根据create_time倒序排列并限制结果数量
        List<Chat> chats = chatMapper.selectList(
                new LambdaQueryWrapper<Chat>()
                        .eq(Chat::getConversationId, conversationId)
                        .orderByDesc(Chat::getCreateTime)
                        .last("LIMIT " + lastN)
        );
        List<Message> messageList=new ArrayList<>(chats.size());
        if(!chats.isEmpty())
        {
            ParserConfig config = new ParserConfig();
            config.setAutoTypeSupport(true);
            for(Chat chat:chats)
            {
                Message message=null;
                if(chat.getClassName().equals(MessageType.USER.getValue()))
                {
                     message = new UserMessage(chat.getMessage());
                } else if (chat.getClassName().equals(MessageType.ASSISTANT.getValue())) {
                    message = new AssistantMessage(chat.getMessage());
                }
                messageList.add(message);
            }
        }
        return messageList;

    }
    @Override
    public void clear(String conversationId) {
        chatMapper.delete(
                new LambdaQueryWrapper<Chat>()
                        .eq(Chat::getConversationId, conversationId)
        );

    }
}
