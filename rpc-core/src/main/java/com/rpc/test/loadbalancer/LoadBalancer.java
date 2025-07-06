package com.rpc.test.loadbalancer;

import com.rpc.test.model.ServiceMetaInfo;

import java.util.List;

public interface LoadBalancer {

    ServiceMetaInfo select(List<ServiceMetaInfo> serviceMetaInfos);

}
