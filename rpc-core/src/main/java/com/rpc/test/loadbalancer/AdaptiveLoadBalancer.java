package com.rpc.test.loadbalancer;

import com.rpc.test.model.ServiceMetaInfo;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * @author QianXiang
 * @version 1.0
 * @description: AdaptiveLoadBalancer 自适应负载均衡
 * 根据服务节点的性能指标（响应时间、成功率等）动态调整权重
 * @date 2025/12/24
 */
public class AdaptiveLoadBalancer implements LoadBalancer {

    /**
     * 服务节点性能指标
     */
    private static class ServiceMetrics {
        // 总调用次数
        private final AtomicInteger totalCalls = new AtomicInteger(0);
        // 成功调用次数
        private final AtomicInteger successCalls = new AtomicInteger(0);
        // 总响应时间（毫秒）
        private final AtomicLong totalResponseTime = new AtomicLong(0);
        // 最后更新时间
        private volatile long lastUpdateTime = System.currentTimeMillis();

        /**
         * 记录一次调用
         * @param success 是否成功
         * @param responseTime 响应时间（毫秒）
         */
        public void recordCall(boolean success, long responseTime) {
            totalCalls.incrementAndGet();
            if (success) {
                successCalls.incrementAndGet();
            }
            totalResponseTime.addAndGet(responseTime);
            lastUpdateTime = System.currentTimeMillis();
        }

        /**
         * 获取平均响应时间
         * @return 平均响应时间（毫秒）
         */
        public double getAverageResponseTime() {
            int total = totalCalls.get();
            if (total == 0) {
                return 0;
            }
            return (double) totalResponseTime.get() / total;
        }

        /**
         * 获取成功率
         * @return 成功率（0-1之间）
         */
        public double getSuccessRate() {
            int total = totalCalls.get();
            if (total == 0) {
                return 1.0; // 默认成功率为100%
            }
            return (double) successCalls.get() / total;
        }

        /**
         * 重置指标（用于定期清理旧数据）
         */
        public void reset() {
            totalCalls.set(0);
            successCalls.set(0);
            totalResponseTime.set(0);
        }
    }

    // 存储每个服务节点的性能指标
    private final Map<String, ServiceMetrics> metricsMap = new ConcurrentHashMap<>();
    
    // 随机数生成器
    private final Random random = new Random();

    // 指标重置间隔（毫秒）- 5分钟
    private static final long METRICS_RESET_INTERVAL = 5 * 60 * 1000;

    @Override
    public ServiceMetaInfo select(List<ServiceMetaInfo> serviceMetaInfos) {
        if (serviceMetaInfos == null || serviceMetaInfos.isEmpty()) {
            return null;
        }

        if (serviceMetaInfos.size() == 1) {
            return serviceMetaInfos.get(0);
        }

        // 清理过期的指标数据
        cleanupOldMetrics();

        // 计算每个服务的权重
        double[] weights = new double[serviceMetaInfos.size()];
        double totalWeight = 0;

        for (int i = 0; i < serviceMetaInfos.size(); i++) {
            ServiceMetaInfo serviceMetaInfo = serviceMetaInfos.get(i);
            String serviceKey = getServiceKey(serviceMetaInfo);
            double weight = calculateWeight(serviceKey);
            weights[i] = weight;
            totalWeight += weight;
        }

        // 如果所有权重都为0，使用随机选择
        if (totalWeight == 0) {
            return serviceMetaInfos.get(random.nextInt(serviceMetaInfos.size()));
        }

        // 使用加权随机选择
        double randomValue = random.nextDouble() * totalWeight;
        double sum = 0;

        for (int i = 0; i < serviceMetaInfos.size(); i++) {
            sum += weights[i];
            if (randomValue <= sum) {
                return serviceMetaInfos.get(i);
            }
        }

        // 兜底返回最后一个
        return serviceMetaInfos.get(serviceMetaInfos.size() - 1);
    }

    /**
     * 计算服务节点的权重
     * 权重 = 基础权重 * 成功率系数 * 响应时间系数
     * 
     * @param serviceKey 服务标识
     * @return 权重值（0-10分）
     */
    private double calculateWeight(String serviceKey) {
        ServiceMetrics metrics = metricsMap.get(serviceKey);
        
        // 如果没有历史数据，返回默认权重
        if (metrics == null || metrics.totalCalls.get() == 0) {
            return 10.0; // 默认满分10分
        }

        double baseWeight = 10.0;
        
        // 成功率系数：成功率越高，系数越接近1
        // 成功率 < 90% 时开始降权
        double successRate = metrics.getSuccessRate();
        double successRateFactor = 1.0;
        if (successRate < 0.9) {
            // 成功率每降低10%，权重降低更多
            successRateFactor = Math.pow(successRate / 0.9, 2);
        }

        // 响应时间系数：响应时间越短，系数越接近1
        // 平均响应时间 > 100ms 时开始降权
        double avgResponseTime = metrics.getAverageResponseTime();
        double responseTimeFactor = 1.0;
        if (avgResponseTime > 100) {
            // 响应时间每增加100ms，显著降低权重
            responseTimeFactor = 100.0 / avgResponseTime;
        }

        // 计算最终权重
        double finalWeight = baseWeight * successRateFactor * responseTimeFactor;
        
        // 确保权重在合理范围内（0.1-10）
        return Math.max(0.1, Math.min(10.0, finalWeight));
    }

    /**
     * 获取服务的唯一标识
     * 
     * @param serviceMetaInfo 服务元数据
     * @return 服务标识
     */
    private String getServiceKey(ServiceMetaInfo serviceMetaInfo) {
        return serviceMetaInfo.getServiceHost() + ":" + serviceMetaInfo.getServicePort();
    }

    /**
     * 记录调用结果（供外部调用，用于收集指标）
     * 
     * @param serviceMetaInfo 服务元数据
     * @param success 是否成功
     * @param responseTime 响应时间（毫秒）
     */
    public void recordCallMetrics(ServiceMetaInfo serviceMetaInfo, boolean success, long responseTime) {
        String serviceKey = getServiceKey(serviceMetaInfo);
        ServiceMetrics metrics = metricsMap.computeIfAbsent(serviceKey, k -> new ServiceMetrics());
        metrics.recordCall(success, responseTime);
    }

    /**
     * 清理过期的指标数据
     */
    private void cleanupOldMetrics() {
        long now = System.currentTimeMillis();
        metricsMap.entrySet().removeIf(entry -> {
            ServiceMetrics metrics = entry.getValue();
            // 如果指标超过重置间隔
            if (now - metrics.lastUpdateTime > METRICS_RESET_INTERVAL) {
                // 如果有调用记录，重置指标但保留条目
                if (metrics.totalCalls.get() > 0) {
                    metrics.reset();
                    metrics.lastUpdateTime = now;
                    return false; // 保留条目
                }
                // 如果没有调用记录且已过期，移除条目（防止内存泄漏）
                return true; // 移除条目
            }
            return false; // 保留未过期的条目
        });
    }

    /**
     * 获取服务节点的当前指标（用于调试和监控）
     * 
     * @param serviceMetaInfo 服务元数据
     * @return 格式化的指标信息
     */
    public String getMetricsInfo(ServiceMetaInfo serviceMetaInfo) {
        String serviceKey = getServiceKey(serviceMetaInfo);
        ServiceMetrics metrics = metricsMap.get(serviceKey);
        
        if (metrics == null || metrics.totalCalls.get() == 0) {
            return String.format("Service: %s - No metrics available", serviceKey);
        }

        return String.format(
            "Service: %s - Calls: %d, Success Rate: %.2f%%, Avg Response Time: %.2fms, Weight: %.2f",
            serviceKey,
            metrics.totalCalls.get(),
            metrics.getSuccessRate() * 100,
            metrics.getAverageResponseTime(),
            calculateWeight(serviceKey)
        );
    }
}
