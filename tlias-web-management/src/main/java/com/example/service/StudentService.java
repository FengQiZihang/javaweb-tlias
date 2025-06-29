package com.example.service;

import com.example.pojo.PageResult;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    /**
     * 分页查询所有学员信息
     */
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    /**
     * 新增学员
     */
    void save(Student student);

    /**
     * 根据id查询学员信息
     */
    Student getInfo(Integer id);

    /**
     * 修改学员信息
     */
    void update(Student student);

    /**
     * 删除学员信息
     */
    void delete(List<Integer> ids);

    /**
     * 学员违规处理
     */
    void violationHandle(Integer id, Integer score);
}
