package com.emoji.export.service;

import com.emoji.export.dto.ExportRequestDTO;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;

public interface ExportService {
    
    /**
     * 导出表情数据
     */
    ResponseEntity<Resource> exportEmojiData(ExportRequestDTO request);
    
    /**
     * 导出用户数据
     */
    ResponseEntity<Resource> exportUserData(ExportRequestDTO request);
    
    /**
     * 导出统计报告
     */
    ResponseEntity<Resource> exportStatisticsReport(ExportRequestDTO request);
    
    /**
     * 清理过期导出文件
     */
    void cleanupExpiredFiles();
}
