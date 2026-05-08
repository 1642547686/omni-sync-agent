package com.omni.sync.controller;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import java.util.*;

@RestController
@RequestMapping("/api/agent")
public class AgentSystemController {

    /**
     * 第一步：模拟核心创意逻辑
     * 接口：POST /api/agent/run
     */
    @PostMapping("/run")
    public Mono<Map<String, Object>> startWorkflow(@RequestBody Map<String, String> request) {
        String product = request.getOrDefault("product", "智能翻译耳机");
        String region = request.getOrDefault("region", "中东市场");

        // 模拟多 Agent 协作流
        return Mono.just(new HashMap<String, Object>())
                .map(ctx -> {
                    System.out.println("1. [Strategist Agent] 正在进行长链推理...");
                    ctx.put("status", "Strategy_Done");
                    ctx.put("strategy", "针对" + region + "，应强调隐私保护并避开特定文化符号。");
                    return ctx;
                })
                .map(ctx -> {
                    System.out.println("2. [Compliance Agent] 正在进行合规反思审查...");
                    ctx.put("compliance_score", 98);
                    ctx.put("is_passed", true);
                    return ctx;
                })
                .map(ctx -> {
                    Map<String, Object> response = new HashMap<>();
                    response.put("code", 200);
                    response.put("result", "Agent 协作成功");
                    response.put("data", ctx);
                    return response;
                });
    }
}
