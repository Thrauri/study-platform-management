package com.ynu.common.OSS.controller;

import com.ynu.common.OSS.service.Impl.FileUploadContext;
import com.ynu.common.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/files")
public class FileUploadController {

    private final FileUploadContext fileUploadContext;

    @Autowired
    public FileUploadController(FileUploadContext fileUploadContext) {
        this.fileUploadContext = fileUploadContext;
    }

    @PostMapping("/upload")
    public Result uploadFile(@RequestParam("file") MultipartFile file,
                             @RequestParam("type") String type) throws IOException {

        String result = fileUploadContext.uploadFile(file, type);
        return Result.ok(result);
    }
}
