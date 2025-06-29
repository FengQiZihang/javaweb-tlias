package com.example.controller;

import lombok.extern.slf4j.Slf4j;
import com.example.pojo.Result;
import com.example.utils.AliyunOSSOperator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    /**
     * 本地磁盘存储方案
     */
    /*@PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws Exception {
        log.info("接受参数：name:{}, age:{}, file:{}", name, age, file);
        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();

        // 新的文件名
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString() + extension;

        // 保存文件
        file.transferTo(new File("D:/images/" + newFileName));
        return Result.success();
    }*/
    @Autowired
    public AliyunOSSOperator ossOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件原始名:{}, 文件大小:{}", file.getOriginalFilename(), file.getSize());
        // 调用阿里云OSS上传文件
        String url = ossOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传成功, url:{}", url);
        return Result.success(url);
    }
}

