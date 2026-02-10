package com.savingya2.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.savingya2.entity.Student;
import com.savingya2.mapper.StudentMapper;
import com.savingya2.service.StudentService;
import org.springframework.stereotype.Service;
import org.apache.poi.ss.usermodel.*;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {
    // 验证学号是否存在
    @Override
    public boolean existsByStudentId(String studentId) {
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        wrapper.eq("student_id", studentId);
        return this.count(wrapper)>0;
    }

    // 从Excel批量导入学生信息
    @Override
    @Transactional
    public int importFromExcel(InputStream inputStream) throws Exception{
        Workbook workbook = null;
        try{
            workbook = WorkbookFactory.create(inputStream);

            Sheet sheet = workbook.getSheetAt(0);
            List<Student> students = new ArrayList<>();

            if(sheet.getLastRowNum() < 1){
                throw new Exception("Excel文件中没有数据");
            }

            for(int i = 1; i <= sheet.getLastRowNum(); i++){
                Row row = sheet.getRow(i);
                if (row == null){
                    continue;
                }

                Student student = new Student();

                // 读取学号
                Cell studentIdCell = row.getCell(0);
                if (studentIdCell != null){
                    String studentId = getCellValueAsString(studentIdCell);
                    if (studentId == null || studentId.trim().isEmpty()){
                        continue;
                    }
                    student.setStudentId(studentId.trim());
                }
                else{
                    continue;
                }

                // 读取姓名
                Cell nameCell = row.getCell(1);
                if (nameCell != null){
                    student.setRealName(getCellValueAsString(nameCell));
                }

                // 读取学院
                Cell collegeCell = row.getCell(2);
                if (collegeCell != null){
                    student.setCollege(getCellValueAsString(collegeCell));
                }

                student.setCreatedAt(LocalDateTime.now());
                students.add(student);
            }

            if (students.isEmpty()){
                throw new Exception("Excel文件中没有有效的学生数据");
            }
            this.saveOrUpdateBatch(students);
            return students.size();
        }
        catch(IOException e){
            throw new Exception("文件读取失败,请确保上传的是有效的Excel文件(.xlsx或.xls格式)");
        }
        finally{
            if (workbook != null){
                try{
                    workbook.close();
                }
                catch (IOException e){
                    e.printStackTrace();
                }
            }
        }
    }

    // 获取单元格的值并转换为字符串
    private String getCellValueAsString(Cell cell){
        if(cell == null){
            return null;
        }

        switch(cell.getCellType()){
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                // 处理日期格式
                if(DateUtil.isCellDateFormatted(cell)){
                    return cell.getDateCellValue().toString();
                }
                // 如果是数字，转换为字符串（去掉小数点）
                double numericValue = cell.getNumericCellValue();
                // 判断是否为整数
                if(numericValue == Math.floor(numericValue)){
                    return String.valueOf((long) numericValue);
                }
                return String.valueOf(numericValue);
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try{
                    return String.valueOf(cell.getNumericCellValue());
                }
                catch (Exception e){
                    return cell.getStringCellValue();
                }
            case BLANK:
                return "";
            default:
                return "";
        }
    }
}
