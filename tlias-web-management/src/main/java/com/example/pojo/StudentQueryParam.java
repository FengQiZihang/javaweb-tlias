package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 学员分页 / 条件查询参数封装
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentQueryParam {
    private Integer page = 1; // 页页码 默认查询第1页
    private Integer pageSize = 10; // 每页显示的记录数 默认每页显示10条记录

    private String name; // 学员姓名
    private Integer degree; // 学历
    private Integer classId; // 班级ID
}