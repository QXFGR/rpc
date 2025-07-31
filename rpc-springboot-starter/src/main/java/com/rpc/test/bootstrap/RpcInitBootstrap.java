package com.rpc.test.bootstrap;

import com.rpc.test.annotation.EnableMyRpc;
import com.rpc.test.app.RpcApp;
import com.rpc.test.config.RpcConfig;
import com.rpc.test.server.NettyRpcServer;
import com.rpc.test.server.RpcServer;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RpcInitBootstrap 框架启动
 * @date 2025/7/30 14:35
 */
public class RpcInitBootstrap implements ImportBeanDefinitionRegistrar {

    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, BeanDefinitionRegistry registry) {
        try {
            boolean isServer = (boolean)importingClassMetadata.getAnnotationAttributes(EnableMyRpc.class.getName()).get("isServer");
            RpcApp.init();
            RpcConfig rpcConfig = RpcApp.getRpcConfig();
            if(isServer){
                RpcServer rpcServer = new NettyRpcServer();
                rpcServer.doStart(rpcConfig.getPort());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
