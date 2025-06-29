package com.example.service;

import com.example.pojo.ClazzCountOption;
import com.example.pojo.JobCountOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    /**
     * 统计员工职位人数
     */
    JobCountOption getEmpJobData();

    /**
     * 统计员工性别人数
     */
    List<Map<String, Object>> getEmpGenderData();

    /**
     * 统计学员学历人数
     */
    List<Map<String, Object>> getStudentDegreeData();

    /**
     * 统计班级学员人数
     */
    ClazzCountOption getStudentCountData();
}
