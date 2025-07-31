package com.rpc.test.bootstrap;

import com.rpc.test.annotation.MyRpcService;
import com.rpc.test.app.RpcApp;
import com.rpc.test.config.RpcConfig;
import com.rpc.test.model.ServiceMetaInfo;
import com.rpc.test.registry.LocalRegistry;
import com.rpc.test.registry.Registry;
import com.rpc.test.registry.RegistryFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

/**
 * @author QianXiang
 * @version 1.0
 * @description: ProviderBootstrap 自动注册服务
 * @date 2025/7/30 11:00
 */
public class ProviderBootstrap implements BeanPostProcessor {

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Class<?> beanClass = bean.getClass();
        MyRpcService annotation = beanClass.getAnnotation(MyRpcService.class);
        // 需要注册
        if(annotation != null){
            Class<?> interfaceClass = annotation.interfaceClass();
            if (interfaceClass == void.class) {
                interfaceClass = beanClass.getInterfaces()[0];
            }
            String interfaceClassName = interfaceClass.getName();
            String serviceVersion = annotation.serviceVersion();
            // 本地注册
            LocalRegistry.registry(interfaceClassName,bean);
            // 远程注册
            RpcConfig rpcConfig = RpcApp.getRpcConfig();
            Registry registry = RegistryFactory.getInstance(rpcConfig.getRegistry());
            ServiceMetaInfo serviceMetaInfo = new ServiceMetaInfo();
            serviceMetaInfo.setServiceName(interfaceClassName);
            serviceMetaInfo.setServiceHost(rpcConfig.getServerHost());
            serviceMetaInfo.setServicePort(rpcConfig.getPort());
            try {
                registry.registry(serviceMetaInfo);
            } catch (Exception e) {
                throw new RuntimeException(interfaceClassName + " 服务注册失败", e);
            }
            System.out.println(interfaceClassName + "注册成功！");
        }
        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }

}
