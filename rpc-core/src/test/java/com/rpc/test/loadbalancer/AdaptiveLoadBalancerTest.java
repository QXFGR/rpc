package com.rpc.test.loadbalancer;

import com.rpc.test.model.ServiceMetaInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author QianXiang
 * @version 1.0
 * @description: AdaptiveLoadBalancerTest 自适应负载均衡测试
 * @date 2025/12/24
 */
public class AdaptiveLoadBalancerTest {

    public static void main(String[] args) {
        System.out.println("=== 自适应负载均衡测试 ===\n");

        // 创建测试服务列表
        List<ServiceMetaInfo> services = new ArrayList<>();
        services.add(new ServiceMetaInfo("testService", null, "localhost", 8081));
        services.add(new ServiceMetaInfo("testService", null, "localhost", 8082));
        services.add(new ServiceMetaInfo("testService", null, "localhost", 8083));

        // 创建自适应负载均衡器
        AdaptiveLoadBalancer loadBalancer = new AdaptiveLoadBalancer();

        // 测试1: 初始状态（所有节点权重相同）
        System.out.println("测试1: 初始状态选择 (所有节点权重相同)");
        Map<String, Integer> selectionCount1 = new HashMap<>();
        for (int i = 0; i < 30; i++) {
            ServiceMetaInfo selected = loadBalancer.select(services);
            String key = selected.getServiceHost() + ":" + selected.getServicePort();
            selectionCount1.put(key, selectionCount1.getOrDefault(key, 0) + 1);
        }
        printSelectionDistribution(selectionCount1);

        // 测试2: 模拟一个节点响应慢
        System.out.println("\n测试2: 模拟节点8082响应慢 (平均200ms)");
        // 为8081记录良好性能
        for (int i = 0; i < 10; i++) {
            loadBalancer.recordCallMetrics(services.get(0), true, 50);
        }
        // 为8082记录较慢性能
        for (int i = 0; i < 10; i++) {
            loadBalancer.recordCallMetrics(services.get(1), true, 200);
        }
        // 为8083记录良好性能
        for (int i = 0; i < 10; i++) {
            loadBalancer.recordCallMetrics(services.get(2), true, 50);
        }

        // 打印各节点指标
        for (ServiceMetaInfo service : services) {
            System.out.println(loadBalancer.getMetricsInfo(service));
        }

        // 再次选择，观察分布变化
        Map<String, Integer> selectionCount2 = new HashMap<>();
        for (int i = 0; i < 30; i++) {
            ServiceMetaInfo selected = loadBalancer.select(services);
            String key = selected.getServiceHost() + ":" + selected.getServicePort();
            selectionCount2.put(key, selectionCount2.getOrDefault(key, 0) + 1);
        }
        System.out.println("\n选择分布 (8082应该被选择更少):");
        printSelectionDistribution(selectionCount2);

        // 测试3: 模拟一个节点失败率高
        System.out.println("\n测试3: 模拟节点8083失败率高 (成功率60%)");
        // 为8083记录高失败率
        for (int i = 0; i < 6; i++) {
            loadBalancer.recordCallMetrics(services.get(2), true, 50);
        }
        for (int i = 0; i < 4; i++) {
            loadBalancer.recordCallMetrics(services.get(2), false, 50);
        }

        // 打印各节点指标
        System.out.println();
        for (ServiceMetaInfo service : services) {
            System.out.println(loadBalancer.getMetricsInfo(service));
        }

        // 再次选择，观察分布变化
        Map<String, Integer> selectionCount3 = new HashMap<>();
        for (int i = 0; i < 30; i++) {
            ServiceMetaInfo selected = loadBalancer.select(services);
            String key = selected.getServiceHost() + ":" + selected.getServicePort();
            selectionCount3.put(key, selectionCount3.getOrDefault(key, 0) + 1);
        }
        System.out.println("\n选择分布 (8083应该被选择更少):");
        printSelectionDistribution(selectionCount3);

        // 测试4: 单节点场景
        System.out.println("\n测试4: 单节点场景");
        List<ServiceMetaInfo> singleService = new ArrayList<>();
        singleService.add(services.get(0));
        ServiceMetaInfo selected = loadBalancer.select(singleService);
        System.out.println("选择的节点: " + selected.getServiceHost() + ":" + selected.getServicePort());

        // 测试5: 空列表场景
        System.out.println("\n测试5: 空列表场景");
        ServiceMetaInfo nullResult = loadBalancer.select(new ArrayList<>());
        System.out.println("选择结果: " + (nullResult == null ? "null (正确)" : "非null (错误)"));

        System.out.println("\n=== 测试完成 ===");
    }

    private static void printSelectionDistribution(Map<String, Integer> distribution) {
        System.out.println("节点选择分布:");
        distribution.forEach((node, count) -> {
            System.out.printf("  %s: %d次 (%.1f%%)\n", 
                node, count, (count * 100.0 / 30));
        });
    }
}
