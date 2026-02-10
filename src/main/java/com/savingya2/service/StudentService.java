package com.savingya2.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.savingya2.entity.Student;

import java.io.InputStream;

public interface StudentService extends IService<Student> {
    boolean existsByStudentId(String studentId);

    int importFromExcel(InputStream inputStream) throws Exception;
}
