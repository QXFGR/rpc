package com.rpc.test;

import com.rpc.test.bootstrap.ProviderBootstrap;
import com.rpc.test.model.ServiceMetaInfo;
import com.rpc.test.service.HelloService;
import com.rpc.test.service.HelloServiceImpl;
import com.rpc.test.service.UserService;
import com.rpc.test.service.UserServiceImpl;

import java.util.ArrayList;
import java.util.List;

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
        List<ServiceMetaInfo> serviceMetaInfos = new ArrayList<>();
        serviceMetaInfos.add(helloServiceMetaInfo);
        serviceMetaInfos.add(userServiceMetaInfo);

        ProviderBootstrap.init(serviceMetaInfos);
    }
}
