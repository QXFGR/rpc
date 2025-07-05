package com.rpc.test;

import com.rpc.test.model.ServiceMetaInfo;
import com.rpc.test.registry.LocalRegistry;
import com.rpc.test.registry.NacosRegistry;
import com.rpc.test.registry.RegistryConstant;
import com.rpc.test.registry.RegistryFactory;
import com.rpc.test.server.NettyRpcServer;
import com.rpc.test.server.RpcServer;
import com.rpc.test.server.SocketRpcServer;
import com.rpc.test.service.HelloService;
import com.rpc.test.service.HelloServiceImpl;
import com.rpc.test.service.UserService;
import com.rpc.test.service.UserServiceImpl;

import java.net.InetSocketAddress;

/**
 * @author QianXiang
 * @version 1.0
 * @description: TestServer
 * @date 2025/6/28 18:54
 */
public class TestServer {
    public static void main(String[] args) {

        HelloService helloService = new HelloServiceImpl();
        UserService userService = new UserServiceImpl();

        ServiceMetaInfo helloServiceMetaInfo = new ServiceMetaInfo(HelloService.class.getName(),helloService);

        ServiceMetaInfo userServiceMetaInfo = new ServiceMetaInfo(UserService.class.getName(),userService);

        LocalRegistry.registry(helloServiceMetaInfo);
        LocalRegistry.registry(userServiceMetaInfo);
        RegistryFactory.getInstance(RegistryConstant.NACOS).registry(userServiceMetaInfo.getServiceName(),new InetSocketAddress("localhost",9000));

        // SocketRpcServer rpcServer = new SocketRpcServer();
        RpcServer rpcServer = new NettyRpcServer();

        rpcServer.doStart(9000);
    }
}
