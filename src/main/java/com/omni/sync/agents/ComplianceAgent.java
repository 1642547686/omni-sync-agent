package com.omni.sync.agents;

import com.omni.sync.model.AgentContext;
import org.springframework.ai.chat.ChatClient;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class ComplianceAgent implements BaseAgent {
    private final ChatClient chatClient;
    public ComplianceAgent(ChatClient chatClient) { this.chatClient = chatClient; }

    @Override
    public Mono<AgentContext> process(AgentContext context) {
        return Mono.fromCallable(() -> {
            String prompt = String.format("你是法律合规官。请审计文案是否符合%s法规。文案：%s。\n" +
                            "如果违规请输出 [REJECT] 及原因，否则输出 [PASS]。",
                    context.getRegion(), context.getCreativeContent());
            String result = chatClient.call(prompt);
            context.setPassed(result.contains("PASS"));
            context.getAuditLogs().add(result);
            return context;
        });
    }
}