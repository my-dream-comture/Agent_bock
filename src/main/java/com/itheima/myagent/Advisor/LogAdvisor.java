package com.itheima.myagent.Advisor;

import com.itheima.myagent.ChatMemory.mysqlChatMemory;
import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.ai.chat.client.advisor.api.*;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.MessageAggregator;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Slf4j
@Component
public class LogAdvisor implements CallAroundAdvisor, StreamAroundAdvisor {
//    private static final Logger log = LoggerFactory.getLogger(LogAdvisor.class);
    private mysqlChatMemory chatMemory;

    public LogAdvisor(mysqlChatMemory chatMemory) {
        this.chatMemory = chatMemory;
    }

    @Override
    public AdvisedResponse aroundCall(AdvisedRequest advisedRequest, CallAroundAdvisorChain chain) {
        advisedRequest = this.before(advisedRequest);
        AdvisedResponse advisedResponse = chain.nextAroundCall(advisedRequest);
        this.observeAfter(advisedResponse);
        return advisedResponse;
    }

    private void observeAfter(AdvisedResponse advisedResponse) {
        log.info("LogAdvisor: {}", advisedResponse.response().getResult().getOutput().getText());
    }

    private AdvisedRequest before(AdvisedRequest advisedRequest) {

        log.info("LogAdvisor: {}", advisedRequest.userText());
        return advisedRequest;
    }

    @Override
    public Flux<AdvisedResponse> aroundStream(AdvisedRequest advisedRequest, StreamAroundAdvisorChain chain) {
        advisedRequest = this.before(advisedRequest);
        Flux<AdvisedResponse> advisedResponses = chain.nextAroundStream(advisedRequest);
        return (new MessageAggregator()).aggregateAdvisedResponse(advisedResponses, this::observeAfter);
    }

    @Override
    public String getName() {
        return this.getClass().getSimpleName();
    }

    @Override
    public int getOrder() {
        return 100;
    }
}
