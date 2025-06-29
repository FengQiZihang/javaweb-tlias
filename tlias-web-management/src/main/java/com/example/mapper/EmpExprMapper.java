package com.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.example.pojo.EmpExpr;

import java.util.List;

/**
 * 员工工作经历
 */
@Mapper
public interface EmpExprMapper {
    /**
     * 批量保存员工工作经历
     */
    void insertBatch(List<EmpExpr> exprList);

    /**
     * 根据员工id批量删除员工工作经历
     */
    void deleteByEmpIds(List<Integer> empIds);
}
