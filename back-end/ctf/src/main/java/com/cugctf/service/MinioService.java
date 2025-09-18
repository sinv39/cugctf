package com.cugctf.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

/**
 * MinIO文件存储服务接口
 */
public interface MinioService {

    /**
     * 上传文件
     * @param file 文件
     * @param fileName 文件名
     * @return 文件访问URL
     */
    String uploadFile(MultipartFile file, String fileName);

    /**
     * 上传文件流
     * @param inputStream 文件流
     * @param fileName 文件名
     * @param contentType 文件类型
     * @return 文件访问URL
     */
    String uploadFile(InputStream inputStream, String fileName, String contentType);

    /**
     * 删除文件
     * @param fileName 文件名
     */
    void deleteFile(String fileName);

    /**
     * 获取文件访问URL
     * @param fileName 文件名
     * @return 预签名URL
     */
    String getFileUrl(String fileName);

    /**
     * 获取预签名下载URL
     * @param fileName 文件名
     * @param expiry 过期时间（秒）
     * @return 预签名URL
     */
    String getPresignedDownloadUrl(String fileName, int expiry);

    /**
     * 检查文件是否存在
     * @param fileName 文件名
     * @return 是否存在
     */
    boolean fileExists(String fileName);

    /**
     * 创建存储桶（如果不存在）
     */
    void createBucketIfNotExists();
}
