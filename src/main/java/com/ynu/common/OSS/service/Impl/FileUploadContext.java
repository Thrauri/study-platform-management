package com.ynu.common.OSS.service.Impl;

import com.ynu.common.OSS.service.FileUploadStrategy;
import com.ynu.common.exception.CustomBusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FileUploadContext {

    private final List<FileUploadStrategy> strategies;

    @Autowired
    public FileUploadContext(List<FileUploadStrategy> strategies) {
        this.strategies = strategies;
    }

    public String uploadFile(MultipartFile file, String type) throws IOException {
        for (FileUploadStrategy strategy : strategies) {
            if (strategy.supports(type)) {
                return strategy.uploadFile(file);
            }
        }
        throw new CustomBusinessException(1004,"不支持的文件类型：" + type);
    }
}
