package com.example.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 班级分页 / 条件查询参数封装
 */
@Data
public class ClazzQueryParam {

    private Integer page     = 1;   // 页页码 默认查询第1页
    private Integer pageSize = 10;  // 每页显示的记录数 默认每页显示10条记录

    private String name;            // 班级名称

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;        // 开课时间

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;          // 结课时间
}

