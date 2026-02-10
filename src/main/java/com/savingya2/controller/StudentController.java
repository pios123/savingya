package com.savingya2.controller;

import com.savingya2.common.Result;
import com.savingya2.entity.Student;
import com.savingya2.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("student")
public class StudentController {
    @Autowired
    StudentService studentService;

    // 添加学生
    @PostMapping()
    public Result<Student> add(@RequestBody Student student) {
        try {
            studentService.save(student);
            return Result.success(student);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 删除学生
    @DeleteMapping("/{studentId}")
    public Result<Boolean> delete(@PathVariable String studentId) {
        try {
            boolean isTrue = studentService.removeById(studentId);
            if (isTrue) {
                return Result.success();
            } else {
                return Result.error("学号不存在");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 修改学生信息
    @PutMapping()
    public Result<Student> update(@RequestBody Student student){
        try{
            boolean isTrue = studentService.updateById(student);
            if (isTrue) {
                return Result.success(student);
            } else {
                return Result.error("学号不存在");
            }
        }
        catch (Exception e){
            return Result.error(e.getMessage());
        }
    }

    // 获得全部学生
    @GetMapping()
    public Result<List<Student>> getAll() {
        try {
            List<Student> list = studentService.list();
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 根据id获得学生信息
    @GetMapping("/{studentId}")
    public Result<Student> geById(@PathVariable String studentId) {
        try {
            Student student = studentService.getById(studentId);
            return Result.success(student);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 验证学号是否存在
    @GetMapping("/exists/{studentId}")
    public Result<Boolean> exists(@PathVariable String studentId){
        try{
            boolean exists = studentService.existsByStudentId(studentId);
            return Result.success(exists);
        }
        catch (Exception e){
            return Result.error(e.getMessage());
        }
    }

    // 从Excel批量导入学生信息
    @PostMapping("/import")
    public Result<String> importFromExcel(@RequestParam("file") MultipartFile file){
        try{
            if(file.isEmpty()){
                return Result.error("文件为空");
            }

            String fileName = file.getOriginalFilename();
            if(fileName == null || (!fileName.endsWith(".xlsx") && !fileName.endsWith(".xls"))){
                return Result.error("请上传Excel文件(.xlsx或.xls)");
            }

            int count = studentService.importFromExcel(file.getInputStream());
            return Result.success("成功导入 " + count + " 条学生信息");
        }
        catch(Exception e){
            return Result.error("导入失败: " + e.getMessage());
        }
    }
}
