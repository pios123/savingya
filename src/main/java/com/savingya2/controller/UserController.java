package com.savingya2.controller;

import com.savingya2.common.Result;
import com.savingya2.entity.User;
import com.savingya2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    // 用户注册
    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        User registeredUser = userService.register(user);
        registeredUser.setPassword(null);
        return Result.success(registeredUser);
    }

    // 添加用户（管理员）
    @PostMapping
    public Result<User> add(@RequestBody User user) {
        try {
            userService.save(user);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 删除用户
    @DeleteMapping("/{userId}")
    public Result<Void> delete(@PathVariable Long userId) {
        try {
            userService.removeById(userId);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 更新用户信息
    @PutMapping
    public Result<User> update(@RequestBody User user) {
        try {
            userService.updateById(user);
            user.setPassword(null);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 根据ID查询用户
    @GetMapping("/{userId}")
    public Result<User> getById(@PathVariable Long userId) {
        try {
            User user = userService.getById(userId);
            if (user != null) {
                user.setPassword(null);
            }
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 查询所有用户
    @GetMapping()
    public Result<List<User>> list() {
        try {
            List<User> list = userService.list();
            list.forEach(user -> user.setPassword(null));
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 根据用户名查询
    @GetMapping("/username/{username}")
    public Result<User> getByUsername(@PathVariable String username) {
        try {
            User user = userService.getByUsername(username);
            if (user != null) {
                user.setPassword(null);
                return Result.success(user);
            } else {
                return Result.error("用户名不存在");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}