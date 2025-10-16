package com.ynu.common.OSS.service.Impl;

import com.ynu.common.OSS.service.FileUploadStrategy;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentUploadStrategy implements FileUploadStrategy {
	@Override
	public boolean supports(String fileType) {
		return "pdf".equalsIgnoreCase(fileType);
	}

	@Override
	public String uploadFile(MultipartFile file) {
		return null;
	}
}
