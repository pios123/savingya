package com.savingya2.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.savingya2.entity.User;

public interface UserService extends IService<User> {
    User register(User user);

    User getByUsername(String username);
}
