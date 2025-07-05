package com.rpc.test.registry;

import java.net.InetSocketAddress;

public interface Registry {

    void registry(String serviceName, InetSocketAddress address);

    InetSocketAddress serviceDiscovery(String serviceName);
}
