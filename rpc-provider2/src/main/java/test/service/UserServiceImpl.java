package test.service;

import com.rpc.test.model.User;
import com.rpc.test.service.UserService;

/**
 * @author QianXiang
 * @version 1.0
 * @description: UserServiceImpl
 * @date 2025/6/29 20:06
 */
public class UserServiceImpl implements UserService {
    @Override
    public User print(User user) {
        System.out.println(user.getName() + " ---- " + "UserServiceImpl");
        return user;
    }
}
