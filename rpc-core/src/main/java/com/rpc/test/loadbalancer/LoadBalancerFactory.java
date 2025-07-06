package com.rpc.test.loadbalancer;

import com.rpc.test.spi.SpiLoader;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 负载均衡工厂
 * @date 2025/7/6 16:21
 */
public class LoadBalancerFactory {

    static {
        SpiLoader.load(LoadBalancer.class);
    }

    /**
     * 获取实例
     *
     * @param key
     * @return
     */
    public static LoadBalancer getInstance(String key) {
        return SpiLoader.getInstance(LoadBalancer.class, key);
    }

}
