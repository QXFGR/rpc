package com.rpc.test.bootstrap;

import com.rpc.test.annotation.MyRpcReference;
import com.rpc.test.proxy.RpcServiceFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;


import java.lang.reflect.Field;

/**
 * @author QianXiang
 * @version 1.0
 * @description: ConsumerBootstrap 服务消费者启动
 * @date 2025/7/30 11:00
 */
public class ConsumerBootstrap implements BeanPostProcessor {

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Class<?> beanClass = bean.getClass();
        Field[] fields = beanClass.getDeclaredFields();
        for(Field field : fields){
            MyRpcReference rpcReference = field.getAnnotation(MyRpcReference.class);
            if(rpcReference != null){
                // 为属性生成代理对象
                Class<?> clazz = rpcReference.interfaceClass();
                if (clazz == void.class) {
                    clazz = field.getType();
                }
                field.setAccessible(true);
                Object proxy = RpcServiceFactory.getProxy(clazz);
                try {
                    field.set(bean,proxy);
                    field.setAccessible(false);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
    }
}
