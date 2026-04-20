package com.javaee.ch06.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
public class FileUploadConfig {

    @Value("${file.upload.basePath}")
    private String basePath;
}
