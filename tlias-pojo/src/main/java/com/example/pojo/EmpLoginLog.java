package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 员工登录日志实体类（非展示类，仅用于记录登录日志）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpLoginLog {
    private Integer id; //ID
    private String username; //登录用户名
    private String password; //登录密码
    private LocalDateTime loginTime; //登录时间
    private Short isSuccess; //是否登录成功, 1:成功, 0:失败
    private String jwt; //成功后, 下发的JWT令牌
    private Long costTime; //登录耗时, 单位:ms
}
