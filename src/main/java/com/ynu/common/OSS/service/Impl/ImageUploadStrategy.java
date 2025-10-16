package com.ynu.common.OSS.service.Impl;

import com.ynu.common.OSS.service.FileUploadStrategy;
import com.ynu.common.utils.OSSUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ImageUploadStrategy implements FileUploadStrategy {

    @Autowired
    private OSSUtil ossUtil;

    @Value("${aliyun.oss.image.max-size}")
    private long maxFileSize; // 图片最大文件大小，单位：字节

    @Override
    public boolean supports(String fileType) {
        return "image".equalsIgnoreCase(fileType);
    }

    @Override
    public String uploadFile(MultipartFile file) throws IOException {

        // 校验文件大小
        if (file.getSize() > maxFileSize) {
            throw new IllegalArgumentException("图片大小超过限制，最大允许上传 " + (maxFileSize / (1024 * 1024)) + " MB！");
        }

        // 生成唯一文件名
        String fileName = generateUniqueFileName(file.getOriginalFilename());

        // 调用 OSSUtil 上传文件
        return ossUtil.uploadFile(file, fileName);
    }

    // 生成唯一文件名
    private String generateUniqueFileName(String originalFileName) {
        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        return "images/" + System.currentTimeMillis() + "_" + Math.random() + fileExtension;
    }
}
