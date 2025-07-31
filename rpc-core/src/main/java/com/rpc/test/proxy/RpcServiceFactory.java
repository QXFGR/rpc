package com.rpc.test.proxy;

import java.lang.reflect.Proxy;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RpcServiceFactory rpc 服务工厂，为springboot集成服务
 * @date 2025/7/31 20:44
 */
public class RpcServiceFactory {

    public static  <T> T getProxy(Class<T> clazz){
        return (T) Proxy.newProxyInstance(clazz.getClassLoader(),new Class[]{clazz},new ServiceProxy());
    }

}
