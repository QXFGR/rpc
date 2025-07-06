package com.rpc.test.app;

import com.rpc.test.config.RpcConfig;
import com.rpc.test.registry.Registry;
import com.rpc.test.registry.RegistryFactory;
import com.rpc.test.utils.ConfigUtils;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RpcApp 供 bootstrap 调用
 * @date 2025/7/6 16:42
 */
public class RpcApp {

    private static volatile RpcConfig rpcConfig;

    public static final String prefix = "myRpc";

    public static void init(){

        RpcConfig newRpcConfig;
        try {
            newRpcConfig = ConfigUtils.loadConfig(RpcConfig.class, prefix);
        } catch (Exception e) {
            newRpcConfig = new RpcConfig();
        }
        init(newRpcConfig);
    }

    public static void init(RpcConfig newRpcConfig){
        rpcConfig = newRpcConfig;

        // 初始化注册中心
        String key = rpcConfig.getRegistry();
        Registry registry = RegistryFactory.getInstance(key);
        registry.init(rpcConfig.getRegistryIp(),rpcConfig.getRegistryPort());

        // 注销服务钩子函数
        Runtime.getRuntime().addShutdownHook(new Thread(registry::destroy));
    }

    public static RpcConfig getRpcConfig() {
        if (rpcConfig == null) {
            synchronized (RpcApp.class) {
                if (rpcConfig == null) {
                    init();
                }
            }
        }
        return rpcConfig;
    }

}
