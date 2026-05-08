package com.omni.sync.model;

import lombok.Builder;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
public class AgentContext {
    private String productInfo;       // 初始输入
    private String region;            // 目标地区
    private String strategyPlan;      // Strategist 输出
    private String finalContent;      // Creative 输出
    @Builder.Default
    private List<String> auditLogs = new ArrayList<>();
    private int retryCount;           // 防止死循环的计数器
    private boolean isPassed;         // 合规标记
}