package com.emoji.emoji.controller;

import com.emoji.common.dto.EmojiSubmitDTO;
import com.emoji.common.response.Result;
import com.emoji.common.vo.EmojiHistoryVO;
import com.emoji.common.vo.EmojiStatisticsVO;
import com.emoji.emoji.service.EmojiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/emoji")
public class EmojiController {
    
    @Autowired
    private EmojiService emojiService;
    
    /**
     * 提交表情反馈
     */
    @PostMapping("/submit")
    public Result<Boolean> submitEmoji(
            @Validated @RequestBody EmojiSubmitDTO submitDTO,
            @RequestHeader("X-User-Id") Long userId) {
        boolean success = emojiService.submitEmoji(submitDTO, userId);
        return Result.success(success);
    }
    
    /**
     * 获取表情历史
     */
    @GetMapping("/history")
    public Result<List<EmojiHistoryVO>> getEmojiHistory(
            @RequestHeader("X-User-Id") Long userId,
            @RequestParam Long courseId,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        
        if (date == null) {
            date = LocalDate.now();
        }
        
        List<EmojiHistoryVO> history = emojiService.getEmojiHistory(userId, courseId, date);
        return Result.success(history);
    }
    
    /**
     * 获取课程表情统计（教师和管理员使用）
     */
    @GetMapping("/statistics/course")
    public Result<EmojiStatisticsVO> getCourseStatistics(
            @RequestParam Long courseId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        
        EmojiStatisticsVO statistics = emojiService.getCourseStatistics(courseId, startDate, endDate);
        return Result.success(statistics);
    }
    
    /**
     * 获取教师课程统计
     */
    @GetMapping("/statistics/teacher")
    public Result<List<EmojiStatisticsVO>> getTeacherStatistics(
            @RequestHeader("X-User-Id") Long teacherId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        
        List<EmojiStatisticsVO> statistics = emojiService.getTeacherCourseStatistics(teacherId, startDate, endDate);
        return Result.success(statistics);
    }
}
