package com.rpc.test;

import com.rpc.test.bootstrap.ConsumerBootstrap;
import com.rpc.test.model.User;
import com.rpc.test.proxy.RpcClientProxy;
import com.rpc.test.service.UserService;

/**
 * @author QianXiang
 * @version 1.0
 * @description: TestClient
 * @date 2025/6/28 18:55
 */
public class TestClient {
    public static void main(String[] args) throws InterruptedException {

        RpcClientProxy proxy = ConsumerBootstrap.init();
        User user = new User();
        UserService userService = proxy.getProxy(UserService.class);

        for(int i = 0; i < 10; i++){
            Thread.sleep(2000);
            user.setName("测试" + i);
            User print = userService.print(user);
            System.out.println(print.getName());
        }

    }
}
