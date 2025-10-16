package com.ynu.common.OSS.service.Impl;

import com.ynu.common.OSS.service.FileUploadStrategy;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class VideoUploadStrategy implements FileUploadStrategy {

    @Override
    public boolean supports(String fileType) {
        return "video".equalsIgnoreCase(fileType);
    }

    @Override
    public String uploadFile(MultipartFile file) {
        // 视频上传逻辑
        // 校验文件类型、大小等
        // 上传到指定存储（如阿里云OSS）
        // 返回文件访问URL
        return "视频上传成功，访问URL：...";
    }
}
