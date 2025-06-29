package com.example.service.Impl;

import com.example.mapper.EmpMapper;
import com.example.mapper.StudentMapper;
import com.example.pojo.ClazzCountOption;
import com.example.pojo.JobCountOption;
import com.example.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobCountOption getEmpJobData() {
        // 1.调用Mapper接口，获取统计数据
        List<Map<String, Object>> list = empMapper.countEmpJobData();
        // 2.获取职位名称列表和职位人数列表
        List<Object> jobList = list.stream()
                .map(dataMap -> dataMap.get("job_name"))
                .toList();
        List<Object> dataList = list.stream()
                .map(dataMap -> dataMap.get("emp_count"))
                .toList();
        // 3.封装成JobOption对象并返回
        return new JobCountOption(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.countStudentDegreeData();
    }

    @Override
    public ClazzCountOption getStudentCountData() {
        // 1.调用Mapper接口，获取统计数据
        List<Map<String, Object>> list = studentMapper.countStudentCountData();
        // 2.获取班级名称列表和班级人数列表
        List<Object> clazzList = list.stream()
                .map(dataMap -> dataMap.get("clazz_name"))
                .toList();
        List<Object> dataList = list.stream()
                .map(dataMap -> dataMap.get("student_total"))
                .toList();
        // 3.封装成ClazzCountOption对象并返回
        return new ClazzCountOption(clazzList, dataList);
    }
}

