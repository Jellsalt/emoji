package com.emoji.emoji.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.emoji.common.entity.EmojiRecord;
import com.emoji.common.dto.EmojiSubmitDTO;
import com.emoji.common.vo.EmojiHistoryVO;
import com.emoji.common.vo.EmojiStatisticsVO;

import java.time.LocalDate;
import java.util.List;

public interface EmojiService extends IService<EmojiRecord> {
    
    /**
     * 提交表情
     */
    boolean submitEmoji(EmojiSubmitDTO submitDTO, Long userId);
    
    /**
     * 获取用户的表情历史
     */
    List<EmojiHistoryVO> getEmojiHistory(Long userId, Long courseId, LocalDate date);
    
    /**
     * 获取课程表情统计
     */
    EmojiStatisticsVO getCourseStatistics(Long courseId, LocalDate startDate, LocalDate endDate);
    
    /**
     * 获取教师所授课程的统计
     */
    List<EmojiStatisticsVO> getTeacherCourseStatistics(Long teacherId, LocalDate startDate, LocalDate endDate);
}
