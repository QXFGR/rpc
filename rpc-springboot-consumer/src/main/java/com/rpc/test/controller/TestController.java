package com.rpc.test.controller;

import com.rpc.test.annotation.MyRpcReference;
import com.rpc.test.model.User;
import com.rpc.test.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author QianXiang
 * @version 1.0
 * @description: TestController
 * @date 2025/7/31 20:54
 */
@RestController
public class TestController {


    @MyRpcReference
    private UserService userService;

    @GetMapping("test")
    public void test(String name){
        User user = new User();
        user.setName(name);
        System.out.println(name);
        userService.print(user);
    }

}
