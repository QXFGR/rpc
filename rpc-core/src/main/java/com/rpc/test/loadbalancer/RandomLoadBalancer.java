package com.rpc.test.loadbalancer;

import com.alibaba.nacos.api.naming.pojo.Instance;
import com.rpc.test.model.ServiceMetaInfo;

import java.util.List;
import java.util.Random;

/**
 * @author QianXiang
 * @version 1.0
 * @description: RandomLoadBalancer 随机 负载均衡
 * @date 2025/7/6 16:16
 */
public class RandomLoadBalancer implements LoadBalancer{
    @Override
    public ServiceMetaInfo select(List<ServiceMetaInfo> serviceMetaInfos) {
        return serviceMetaInfos.get(new Random().nextInt(serviceMetaInfos.size()));
    }
}
