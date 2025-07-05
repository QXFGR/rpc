package com.rpc.test.registry;

import com.rpc.test.spi.SpiLoader;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 注册中心工厂
 * @date 2025/7/5 21:09
 */
public class RegistryFactory {

    static {
        SpiLoader.load(Registry.class);
    }

    /**
     * 获取实例
     *
     * @param key
     * @return
     */
    public static Registry getInstance(String key) {
        return SpiLoader.getInstance(Registry.class, key);
    }

}
