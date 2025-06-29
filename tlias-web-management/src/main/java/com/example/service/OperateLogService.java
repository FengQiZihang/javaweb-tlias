package com.example.service;

import com.example.pojo.PageResult;

import java.util.Map;

public interface OperateLogService {
    /**
     * 分页查询
     */
    PageResult<Map<String, Object>> page(int page, int pageSize);
}

