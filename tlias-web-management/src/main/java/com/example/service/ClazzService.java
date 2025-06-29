package com.example.service;

import com.example.pojo.Clazz;
import com.example.pojo.ClazzQueryParam;
import com.example.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    /**
     * 班级分页 / 条件查询
     */
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    /**
     * 查询所有班级信息
     */
    List<Clazz> findAll();

    /**
     * 新增班级
     */
    void save(Clazz clazz);

    /**
     * 根据id查询班级信息
     */
    Clazz getInfo(Integer id);

    /**
     * 修改班级
     */
    void update(Clazz clazz);

    /**
     * 删除班级
     */
    void delete(Integer id);
}