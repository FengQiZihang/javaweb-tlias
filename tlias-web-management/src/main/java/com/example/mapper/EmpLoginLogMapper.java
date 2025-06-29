package com.example.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import com.example.pojo.EmpLoginLog;

/**
 * 登录日志表 Mapper
 */
@Mapper
public interface EmpLoginLogMapper {

    @Insert("insert emp_login_log (username, password, login_time, is_success, jwt, cost_time)" +
            "values (#{username}, #{password}, #{loginTime}, #{isSuccess}, #{jwt}, #{costTime})")
    void insert(EmpLoginLog log);
}

