package com.rpc.test.service;

import com.rpc.test.annotation.MyRpcService;
import com.rpc.test.model.User;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * @author QianXiang
 * @version 1.0
 * @description: UserServiceImpl
 * @date 2025/7/30 14:51
 */
@MyRpcService
@Component
public class UserServiceImpl implements UserService{
    @Override
    public User print(User user) {
        System.out.println(user.name + "------springboot 自动注册");
        return user;
    }
}
