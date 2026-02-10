package com.savingya2.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("student")
public class Student {
    @TableId
    private String studentId;       // 学号
    private String realName;            // 姓名
    private String college;         // 学院
    private LocalDateTime createdAt;// 创建时间
    private LocalDateTime updatedAt;  //修改时间
    private boolean status;           // 是否被注册
}
