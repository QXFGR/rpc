package com.rpc.test.registry;

import com.rpc.test.model.ServiceMetaInfo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 本地注册中心 LocalRegitry
 * @date 2025/6/29 19:44
 */
public class LocalRegistry {

    private static final Map<String,Object> map = new ConcurrentHashMap<>();

    /**
     * 注册服务
     *
     * @param serviceMetaInfo
     */
    public static void registry(ServiceMetaInfo serviceMetaInfo){
        map.put(serviceMetaInfo.getServiceName(),serviceMetaInfo.getClazz());
    }

    /**
     * 注册服务
     *
     * @param serviceName
     */
    public static Object get(String serviceName){
        return map.get(serviceName);
    }

    /**
     * 删除服务
     *
     * @param serviceName
     */
    public static void remove(String serviceName) {
        map.remove(serviceName);
    }

}
