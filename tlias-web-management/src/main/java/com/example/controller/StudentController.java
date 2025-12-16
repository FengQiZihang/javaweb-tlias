package com.example.controller;

import lombok.extern.slf4j.Slf4j;
import com.example.anno.LogOperation;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;
import com.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 分页查询
     */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {
        log.info("学生列表查询参数: {}", studentQueryParam);
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 新增学员
     */
    @LogOperation
    @PostMapping
    public Result save(@RequestBody Student student) {
        log.info("新增学生: {}", student);
        studentService.save(student);
        return Result.success();
    }

    /**
     * 根据id查询学员信息
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("查询学员id: {}", id);
        Student student = studentService.getInfo(id);
        return Result.success(student);
    }

    /**
     * 修改学员信息
     */
    @LogOperation
    @PutMapping
    public Result update(@RequestBody Student student) {
        log.info("修改学员信息: {}", student);
        studentService.update(student);
        return Result.success();
    }

    /**
     * 删除学员信息
     */
    @LogOperation
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("删除学员: {}", ids);
        studentService.delete(ids);
        return Result.success();
    }

    /**
     * 学员违纪处理
     */
    @LogOperation
    @PutMapping("violation/{id}/{score}")
    public Result violationHandle(@PathVariable Integer id , @PathVariable Integer score) {
        log.info("处理学员违纪: id:{}, score:{}", id, score);
        studentService.violationHandle(id, score);
        return Result.success();
    }

}
