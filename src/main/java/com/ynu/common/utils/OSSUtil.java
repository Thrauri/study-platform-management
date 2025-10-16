package com.ynu.common.utils;

import com.aliyun.oss.OSS;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Component
public class OSSUtil {

    private final OSS ossClient;

    @Value("${aliyun.oss.bucketName}")
    private String bucketName;

    @Value("${aliyun.oss.endpoint}")
    private String endpoint;

    public OSSUtil(OSS ossClient) {
        this.ossClient = ossClient;
    }

    public String uploadFile(MultipartFile file, String fileName) throws IOException {
        try (InputStream inputStream = file.getInputStream()) {
            ossClient.putObject(bucketName, fileName, inputStream);
        }
        return generateFileUrl(fileName);
    }

    private String generateFileUrl(String fileName) {
        return "https://" + bucketName + "." + endpoint.replace("https://", "") + "/" + fileName;
    }
}
