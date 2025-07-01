package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


/**
 * 员工分页 / 条件查询参数封装
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpQueryParam {
    private Integer page = 1; // 页码 默认查询第1页
    private Integer pageSize = 10; // 每页显示的记录数 默认每页显示10条记录

    private String name; // 姓名
    private Integer gender; // 性别

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin; // 入职开始时间

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end; // 入职结束时间
}
