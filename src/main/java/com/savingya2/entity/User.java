package com.savingya2.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long userId;
    private String username;

    @NotBlank(message = "密码不能为空")

    private String password;

    private String phone;
    private String studentId;
    private String realName;
    private String college;
    private Integer creditScore;
    private String dormitory;
    private String avatar;
    private Integer status;
    private LocalDateTime createdAt;
}