package com.omni.sync.agents;
import com.omni.sync.model.AgentContext;
import reactor.core.publisher.Mono;

public interface BaseAgent {
    Mono<AgentContext> process(AgentContext context);
}