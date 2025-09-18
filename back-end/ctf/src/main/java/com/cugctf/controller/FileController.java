package com.cugctf.controller;

import com.cugctf.common.Result;
import com.cugctf.service.MinioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

/**
 * 文件上传控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/file")
@RequiredArgsConstructor
public class FileController {

    private final MinioService minioService;

    /**
     * 上传文件
     */
    @PostMapping("/upload")
    public Result<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return Result.error("文件不能为空");
            }

            // 检查文件大小（10MB限制）
            if (file.getSize() > 10 * 1024 * 1024) {
                return Result.error("文件大小不能超过10MB");
            }

            // 检查文件类型
            String contentType = file.getContentType();
            if (contentType == null || !isAllowedFileType(contentType)) {
                return Result.error("不支持的文件类型");
            }

            // 上传文件
            String fileName = file.getOriginalFilename();
            String fileUrl = minioService.uploadFile(file, fileName);

            Map<String, String> result = new HashMap<>();
            result.put("fileName", fileName);
            result.put("fileUrl", fileUrl);

            return Result.success("文件上传成功", result);

        } catch (Exception e) {
            log.error("文件上传失败", e);
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 删除文件
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteFile(@RequestParam("fileName") String fileName) {
        try {
            minioService.deleteFile(fileName);
            return Result.success("文件删除成功", null);
        } catch (Exception e) {
            log.error("文件删除失败", e);
            return Result.error("文件删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取文件下载链接
     */
    @GetMapping("/download-url")
    public Result<Map<String, String>> getDownloadUrl(@RequestParam("fileName") String fileName) {
        try {
            if (!minioService.fileExists(fileName)) {
                return Result.error("文件不存在");
            }

            String downloadUrl = minioService.getPresignedDownloadUrl(fileName, 3600); // 1小时过期

            Map<String, String> result = new HashMap<>();
            result.put("fileName", fileName);
            result.put("downloadUrl", downloadUrl);

            return Result.success("获取下载链接成功", result);

        } catch (Exception e) {
            log.error("获取下载链接失败", e);
            return Result.error("获取下载链接失败: " + e.getMessage());
        }
    }

    /**
     * 检查允许的文件类型
     */
    private boolean isAllowedFileType(String contentType) {
        // 允许的文件类型
        return contentType.startsWith("image/") ||
               contentType.startsWith("application/") ||
               contentType.startsWith("text/") ||
               contentType.equals("application/zip") ||
               contentType.equals("application/x-zip-compressed") ||
               contentType.equals("application/x-rar-compressed") ||
               contentType.equals("application/pdf");
    }
}
