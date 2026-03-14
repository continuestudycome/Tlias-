package com.lzq.tilaswebbackend.controller;

import com.lzq.tilaswebbackend.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@RestController
public class UploadController {

    @Value("${app.upload-dir}")
    private String uploadDir;

    @Value("${app.upload-base-url}")
    private String uploadBaseUrl;

    @PostMapping("/upload")
    public Result<?> upload(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return Result.error("文件不能为空");
        }
        Path dir = Path.of(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(dir);

        String ext = StringUtils.getFilenameExtension(file.getOriginalFilename());
        String datePrefix = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String name = datePrefix + "-" + UUID.randomUUID() + (ext == null ? "" : ("." + ext));
        Path target = dir.resolve(name);
        file.transferTo(target);

        String url = uploadBaseUrl + "/" + name;
        return Result.success(url);
    }
}

