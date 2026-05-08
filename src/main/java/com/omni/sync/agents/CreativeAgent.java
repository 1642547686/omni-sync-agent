package com.omni.sync.agents;

import com.omni.sync.model.AgentContext;
import org.springframework.ai.chat.ChatClient;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class CreativeAgent implements BaseAgent {
    private final ChatClient chatClient;
    public CreativeAgent(ChatClient chatClient) { this.chatClient = chatClient; }

    @Override
    public Mono<AgentContext> process(AgentContext context) {
        return Mono.fromCallable(() -> {
            String prompt = String.format("请根据以下策略为产品生成营销文案：\n策略：%s\n要求：符合%s文化偏好。",
                    context.getStrategyPlan(), context.getRegion());
            context.setCreativeContent(chatClient.call(prompt));
            return context;
        });
    }
}