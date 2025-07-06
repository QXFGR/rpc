package com.rpc.test.bootstrap;

import com.rpc.test.app.RpcApp;
import com.rpc.test.config.RpcConfig;
import com.rpc.test.model.ServiceMetaInfo;
import com.rpc.test.registry.LocalRegistry;
import com.rpc.test.registry.Registry;
import com.rpc.test.registry.RegistryFactory;
import com.rpc.test.server.NettyRpcServer;
import com.rpc.test.server.RpcServer;

import java.net.InetSocketAddress;
import java.util.List;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 服务提供者启动类（初始化）
 * @date 2025/7/6 16:42
 */
public class ProviderBootstrap {

    public static void init(List<ServiceMetaInfo> serviceMetaInfos){
        RpcApp.init();

        final RpcConfig config = RpcApp.getRpcConfig();
        String key = config.getRegistry();
        String serviceHost = config.getServerHost();
        Integer servicePort = config.getPort();
        Registry registry = RegistryFactory.getInstance(key);
        // 注册服务
        for(ServiceMetaInfo serviceMetaInfo : serviceMetaInfos){
            String serviceName = serviceMetaInfo.getServiceName();
            Object clazz = serviceMetaInfo.getClazz();
            // 本地注册
            LocalRegistry.registry(serviceName,clazz);
            // 服务中心
            serviceMetaInfo.setServiceHost(serviceHost);
            serviceMetaInfo.setServicePort(servicePort);
            registry.registry(serviceMetaInfo);
        }

        RpcServer rpcServer = new NettyRpcServer();
        rpcServer.doStart(config.getPort());
    }

}
