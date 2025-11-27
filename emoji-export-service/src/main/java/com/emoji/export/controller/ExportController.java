package com.emoji.export.controller;

import com.emoji.export.dto.ExportRequestDTO;
import com.emoji.export.service.ExportService;
import com.emoji.common.response.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/export")
public class ExportController {

    private static final Logger log = LoggerFactory.getLogger(ExportController.class);

    @Autowired
    private ExportService exportService;

    /**
     * 导出表情数据
     */
    @PostMapping("/emoji")
    public ResponseEntity<Resource> exportEmojiData(@Validated @RequestBody ExportRequestDTO request) {
        log.info("接收表情数据导出请求: {}", request);
        return exportService.exportEmojiData(request);
    }

    /**
     * 导出用户数据
     */
    @PostMapping("/users")
    public ResponseEntity<Resource> exportUserData(@Validated @RequestBody ExportRequestDTO request) {
        log.info("接收用户数据导出请求: {}", request);
        return exportService.exportUserData(request);
    }

    /**
     * 导出统计报告
     */
    @PostMapping("/statistics")
    public ResponseEntity<Resource> exportStatisticsReport(@Validated @RequestBody ExportRequestDTO request) {
        log.info("接收统计报告导出请求: {}", request);
        return exportService.exportStatisticsReport(request);
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("Export Service is running");
    }
}