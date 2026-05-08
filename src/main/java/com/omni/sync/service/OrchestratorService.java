package com.omni.sync.service;

import com.omni.sync.agents.*;
import com.omni.sync.model.AgentContext;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class OrchestratorService {
    private final StrategistAgent strategist;
    private final ComplianceAgent compliance;
    private final CreativeAgent creative;

    private static final int MAX_RETRY = 3; // 难点突破：防止 Agent 之间死循环

    public OrchestratorService(StrategistAgent s, ComplianceAgent comp, CreativeAgent crea) {
        this.strategist = s;
        this.compliance = comp;
        this.creative = crea;
    }

    public Mono<AgentContext> executeWorkflow(String product, String region) {
        AgentContext context = AgentContext.builder()
                .productInfo(product)
                .region(region)
                .build();

        return strategist.analyze(context)
                .flatMap(creative::generate)
                .flatMap(this::verifyAndRetry);
    }

    // 难点实现：对抗性反思 (Reflection) 与自修复
    private Mono<AgentContext> verifyAndRetry(AgentContext ctx) {
        return compliance.audit(ctx).flatMap(auditedCtx -> {
            if (auditedCtx.isPassed() || auditedCtx.getRetryCount() >= MAX_RETRY) {
                return Mono.just(auditedCtx);
            } else {
                auditedCtx.setRetryCount(auditedCtx.getRetryCount() + 1);
                // 将审计失败原因反馈给 CreativeAgent 重新生成
                return creative.generate(auditedCtx).flatMap(this::verifyAndRetry);
            }
        });
    }
}