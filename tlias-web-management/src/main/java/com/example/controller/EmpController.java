package com.example.controller;

import lombok.extern.slf4j.Slf4j;
import com.example.anno.LogOperation;
import com.example.pojo.Emp;
import com.example.pojo.EmpQueryParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 员工管理Controller
 */
@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    ///**
    // * 分页查询
    // * 访问路径: http://localhost:8080/emps?page=1&pageSize=10&name=阮&gender=1&begin=2010-01-01&end=2015-01-01
    // */
    //@GetMapping
    //public Result page(@RequestParam(defaultValue = "1") Integer page,
    //                   @RequestParam(defaultValue = "10") Integer pageSize,
    //                   String name, Integer gender,
    //                   @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate begin,
    //                   @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end) {
    //    log.info("分页查询, page: {}, pageSize: {}, name: {}, gender: {}, begin: {}, end: {}",
    //            page, pageSize, name, gender, begin, end);
    //    PageResult<Emp> pageResult = empService.page(page, pageSize, name, gender, begin, end);
    //    return Result.success(pageResult);
    //}

    /**
     * 分页查询
     */
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("员工查询参数对象empQueryParam:{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 新增员工
     */
    @LogOperation
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("新增员工: {}", emp);
        empService.save(emp);
        return Result.success();
    }

    /**
     * 删除员工
     */
    @LogOperation
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工: {}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /**
     * 根据id查询员工
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("根据id查询员工: {}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /**
     * 修改员工
     */
    @LogOperation
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工: {}", emp);
        empService.update(emp);
        return Result.success();
    }

    /**
     * 查询所有员工信息
     */
    @GetMapping("/list")
    public Result list() {
        log.info("查询所有员工信息");
        List<Emp> empList = empService.list();
        return Result.success(empList);
    }
}