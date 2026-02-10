package com.savingya2.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.savingya2.entity.User;
import com.savingya2.entity.Student;
import com.savingya2.mapper.UserMapper;
import com.savingya2.service.StudentService;
import com.savingya2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Autowired
    StudentService studentService;

    @Override
    @Transactional
    public User register(User user) {
        // 验证学号是否存在于学生表
        Student student = studentService.getById(user.getStudentId());
        if(student == null){
            throw new RuntimeException("学号不存在，请联系管理员");
        }

        // 检查学号是否已被注册
        if(student.isStatus()){
            throw new RuntimeException("该学号已被注册");
        }

        // 检查用户名是否已存在
        QueryWrapper<User> usernameWrapper = new QueryWrapper<>();
        usernameWrapper.eq("username", user.getUsername());
        if(this.count(usernameWrapper) > 0){
            throw new RuntimeException("用户名已存在");
        }

        // 自动填充真实姓名和学院
        user.setRealName(student.getRealName());
        user.setCollege(student.getCollege());

        // 将学生的status设置为已被注册
        student.setStatus(true);
        studentService.updateById(student);

        // 保存用户
        this.save(user);
        return user;
    }

    @Override
    public User getByUsername(String username) {
        QueryWrapper<User> usernameWrapper = new QueryWrapper<>();
        usernameWrapper.eq("username", username);
        return this.getOne(usernameWrapper);
    }
}
