package com.rpc.test.bootstrap;

import com.rpc.test.app.RpcApp;
import com.rpc.test.client.NettyRpcClient;
import com.rpc.test.client.RpcClient;
import com.rpc.test.config.RpcConfig;
import com.rpc.test.proxy.RpcClientProxy;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 服务消费者启动类（初始化）
 * @date 2025/7/6 16:43
 */
public class ConsumerBootstrap {
    public static RpcClientProxy init(){
        RpcApp.init();

        final RpcConfig config = RpcApp.getRpcConfig();

        String host = config.getServerHost();
        Integer port = config.getPort();

        RpcClient client = new NettyRpcClient(host,port);

        return new RpcClientProxy(client);

    }
}
