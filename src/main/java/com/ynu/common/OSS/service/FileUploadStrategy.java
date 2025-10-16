package com.ynu.common.OSS.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileUploadStrategy {
	boolean supports(String fileType);
    String uploadFile(MultipartFile file) throws IOException;
}
