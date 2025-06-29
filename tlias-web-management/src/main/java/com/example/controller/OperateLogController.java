package com.example.controller;

import lombok.extern.slf4j.Slf4j;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.OperateLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/log")
public class OperateLogController {

    @Autowired
    private OperateLogService operateLogService;

    /**
     * 日志信息分页查询
     */
    @RequestMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(defaultValue = "10") int pageSize) {
        log.info("日志信息分页查询, page:{}, pageSize:{}", page, pageSize);
        PageResult<Map<String, Object>> pageResult = operateLogService.page(page, pageSize);
        return Result.success(pageResult);
    }
}
