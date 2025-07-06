package com.rpc.test.registry;

import com.alibaba.nacos.api.exception.NacosException;
import com.alibaba.nacos.api.naming.NamingFactory;
import com.alibaba.nacos.api.naming.NamingService;
import com.alibaba.nacos.api.naming.pojo.Instance;
import com.rpc.test.model.ServiceMetaInfo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author QianXiang
 * @version 1.0
 * @description: NacosRegistry
 * @date 2025/7/5 18:26
 */
public class NacosRegistry implements Registry{

    private  String SERVER_ADDR;

    private static NamingService namingService = null;

    private final Set<String> localRegisterSet = new HashSet<>();


    @Override
    public void init(String ip,Integer port) {
        try {
            SERVER_ADDR = ip + ":" + port;
            System.out.println(SERVER_ADDR);
            namingService = NamingFactory.createNamingService(SERVER_ADDR);
        } catch (NacosException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void registry(ServiceMetaInfo serviceMetaInfo){
        try {
            namingService.registerInstance(serviceMetaInfo.getServiceName(),
                    serviceMetaInfo.getServiceHost(),serviceMetaInfo.getServicePort());
            localRegisterSet.add(serviceMetaInfo.getServiceName());
        } catch (NacosException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ServiceMetaInfo> serviceDiscovery(String serviceName){
        try {
            List<Instance> instances = namingService.getAllInstances(serviceName);
            return instances.stream()
                    .filter(Instance::isEnabled)
                    .filter(Instance::isHealthy)
                    .map(instance -> {
                        ServiceMetaInfo info = new ServiceMetaInfo();
                        info.setServiceName(instance.getServiceName());
                        info.setServiceHost(instance.getIp());
                        info.setServicePort(instance.getPort());
                        return info;
                    })
                    .collect(Collectors.toList());
        } catch (NacosException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void destroy() {
        String[] parts = SERVER_ADDR.split(":");
        String ip = parts[0];
        int port = Integer.parseInt(parts[1]);
        for(String key : localRegisterSet){
            try {
                namingService.deregisterInstance(key, ip, port);
            } catch (NacosException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
