package com.example.service.Impl;

import com.example.mapper.OperateLogMapper;
import com.example.pojo.PageResult;
import com.example.service.OperateLogService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class OperateLogServiceImpl implements OperateLogService {
    @Autowired
    private OperateLogMapper operateLogMapper;
    @Override
    public PageResult<Map<String, Object>> page(int page, int pageSize) {
        // 1. 设置分页参数(PageHelper)
        PageHelper.startPage(page, pageSize);
        // 2. 执行查询（紧跟着的一条 SQL 会被分页插件拦截）
        List<Map<String, Object>> rows = operateLogMapper.list();
        // 3. 解析总条数
        long total = ((Page<?>) rows).getTotal();
        // 4. 解析查询结果，并封装
        return new PageResult<>(total, rows);
    }
}
