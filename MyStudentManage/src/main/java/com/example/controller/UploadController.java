package com.example.controller;

import com.example.utils.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

/**
 * 文件上传
 */
@RestController
public class UploadController {
    @Value("${fileupload-path}")
    private String dir;
    @PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        //获取原文件名
        String originalFilename = file.getOriginalFilename();
        
        //UUID
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));//获取文件后缀名
        String fileName = UUID.randomUUID().toString() + extension;//使用UUID加上文件后缀名作为新文件名
        
        //保存文件，使用向对应的路径保存文件
        //注意：在开发环境中，保存文件的路径是相对于项目的根目录的
        String path = dir + "image/" + fileName;
        file.transferTo(new File(path));
        
        return Result.success(fileName);//返回文件路径，完成文件回显
    }
}
