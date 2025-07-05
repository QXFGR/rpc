package com.rpc.test.registry;

import com.alibaba.nacos.api.exception.NacosException;
import com.alibaba.nacos.api.naming.NamingFactory;
import com.alibaba.nacos.api.naming.NamingService;
import com.alibaba.nacos.api.naming.pojo.Instance;

import java.net.InetSocketAddress;
import java.util.List;

/**
 * @author QianXiang
 * @version 1.0
 * @description: NacosRegistry
 * @date 2025/7/5 18:26
 */
public class NacosRegistry implements Registry{

    private static final String SERVER_ADDR = "120.55.79.221:8848";

    private static NamingService namingService = null;

    static {
        try {
            namingService = NamingFactory.createNamingService(SERVER_ADDR);
        } catch (NacosException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void registry(String serviceName, InetSocketAddress address){
        try {
            namingService.registerInstance(serviceName,address.getHostName(),address.getPort());
        } catch (NacosException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public InetSocketAddress serviceDiscovery(String serviceName){
        try {
            List<Instance> instances = namingService.getAllInstances(serviceName);
            Instance instance = instances.get(0);
            return new InetSocketAddress(instance.getIp(),instance.getPort());
        } catch (NacosException e) {
            throw new RuntimeException(e);
        }
    }

}
