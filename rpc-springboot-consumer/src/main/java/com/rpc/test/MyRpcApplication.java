package com.rpc.test;

import com.rpc.test.annotation.EnableMyRpc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author QianXiang
 * @version 1.0
 * @description: MyRpcApplication
 * @date 2025/7/30 14:50
 */
@SpringBootApplication
@EnableMyRpc(isServer = false)
public class MyRpcApplication {
    public static void main(String[] args) {
        try {
            SpringApplication.run(MyRpcApplication.class,args);
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
