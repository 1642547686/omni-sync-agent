package com.omni.sync.agents;

import com.omni.sync.model.AgentContext;
import org.springframework.ai.chat.ChatClient;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class StrategistAgent {
    private final ChatClient chatClient;

    public StrategistAgent(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public Mono<AgentContext> analyze(AgentContext context) {
        String prompt = String.format(
                "你是一个出海战略专家。请针对产品 %s 在 %s 市场的表现进行思维链(CoT)分析：\n" +
                        "1. 识别当地法律与宗教禁忌点。\n" +
                        "2. 拆解受众心理痛点。\n" +
                        "3. 输出一份详细的创作指令集。",
                context.getProductInfo(), context.getRegion());

        return Mono.fromCallable(() -> {
            String plan = chatClient.call(prompt);
            context.setStrategyPlan(plan);
            return context;
        });
    }
}