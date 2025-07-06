package test.service;

import com.rpc.test.model.User;
import com.rpc.test.service.HelloService;

/**
 * @author QianXiang
 * @version 1.0
 * @description: 接口实现 作为服务端
 * @date 2025/6/28 18:09
 */
public class HelloServiceImpl implements HelloService {
    @Override
    public void sayHello(User user) {
        System.out.println("你好 " + user.getName() + " ---- " + "HelloServiceImpl");
    }
}
