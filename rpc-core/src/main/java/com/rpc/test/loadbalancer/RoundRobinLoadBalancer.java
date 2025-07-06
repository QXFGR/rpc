package com.rpc.test.loadbalancer;

import com.alibaba.nacos.api.naming.pojo.Instance;
import com.rpc.test.model.ServiceMetaInfo;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 轮询 负载均衡
 * @date 2025/7/6 16:17
 */
public class RoundRobinLoadBalancer implements LoadBalancer{

    private final AtomicInteger currentIndex = new AtomicInteger(0);

    @Override
    public ServiceMetaInfo select(List<ServiceMetaInfo> serviceMetaInfos) {
        int size = serviceMetaInfos.size();
        if(size == 1){
            return serviceMetaInfos.get(0);
        }
        int index = currentIndex.getAndIncrement() % size;
        return serviceMetaInfos.get(index);
    }
}
