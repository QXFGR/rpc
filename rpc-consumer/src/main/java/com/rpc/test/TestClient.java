package com.rpc.test;

import com.rpc.test.client.NettyRpcClient;
import com.rpc.test.client.RpcClient;
import com.rpc.test.client.SocketRpcClient;
import com.rpc.test.model.User;
import com.rpc.test.proxy.RpcClientProxy;
import com.rpc.test.service.HelloService;
import com.rpc.test.service.UserService;

/**
 * @author QianXiang
 * @version 1.0
 * @description: TestClient
 * @date 2025/6/28 18:55
 */
public class TestClient {
    public static void main(String[] args) throws InterruptedException {
        RpcClient client = new NettyRpcClient("127.0.0.1",9000);
        // RpcClient client = new SocketRpcClient("127.0.0.1",9000);
        RpcClientProxy proxy = new RpcClientProxy(client);
        HelloService helloService = proxy.getProxy(HelloService.class);
        User user = new User();
        user.setName("测试");
        // helloService.sayHello(user);

        UserService userService = proxy.getProxy(UserService.class);

        for(int i = 0;i < 10;i++){
            Thread.sleep(2000);
            user.setName("测试" + i);
            User print = userService.print(user);
            System.out.println(print.getName());
        }

    }
}
