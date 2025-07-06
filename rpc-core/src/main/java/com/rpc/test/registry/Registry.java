package com.rpc.test.registry;

import com.rpc.test.model.ServiceMetaInfo;

import java.net.InetSocketAddress;
import java.util.List;

public interface Registry {

    void init(String ip,Integer port);

    void registry(ServiceMetaInfo serviceMetaInfo);

    List<ServiceMetaInfo> serviceDiscovery(String serviceName);

    void destroy();
}
