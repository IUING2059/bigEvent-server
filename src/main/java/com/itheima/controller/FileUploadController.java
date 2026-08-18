package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import com.itheima.utils.AliyunOSSProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
public class FileUploadController {
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result<String> upload(MultipartFile file) throws Exception {
        String originalFileName = file.getOriginalFilename();
        //判空，解决空指针警告
        if (originalFileName == null) {
            return Result.error("文件名不能为空");
        }
        String fileName = UUID.randomUUID() + originalFileName.substring(originalFileName.lastIndexOf("."));

        // ✅删掉 new！！直接使用Spring注入好的对象 aliyunOSSOperator
        String URL = aliyunOSSOperator.upload(file.getBytes(), fileName);

        return Result.success(URL);
    }

}