package com.emoji.emoji.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.emoji.common.dto.EmojiSubmitDTO;
import com.emoji.common.entity.EmojiRecord;
import com.emoji.common.exception.BusinessException;
import com.emoji.common.util.AnonymousIdUtil;
import com.emoji.common.vo.EmojiHistoryVO;
import com.emoji.common.vo.EmojiStatisticsVO;
import com.emoji.emoji.mapper.EmojiRecordMapper;
import com.emoji.emoji.service.EmojiService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmojiServiceImpl extends ServiceImpl<EmojiRecordMapper, EmojiRecord> implements EmojiService {

    @Override
    public boolean submitEmoji(EmojiSubmitDTO submitDTO, Long userId) {
        // 生成匿名用户ID（确保同一学生在同一课程中ID一致）
        String anonymousUserId = AnonymousIdUtil.generateAnonymousId(userId, submitDTO.getCourseId());
        
        // 检查今天是否已经提交过（防止重复提交）
        int todayCount = this.baseMapper.countTodaySubmission(anonymousUserId, submitDTO.getCourseId());
        if (todayCount > 0) {
            throw new BusinessException("今天已经提交过表情反馈");
        }
        
        // 创建表情记录
        EmojiRecord record = new EmojiRecord();
        record.setAnonymousUserId(anonymousUserId);
        record.setCourseId(submitDTO.getCourseId());
        record.setEmojiType(submitDTO.getEmojiType());
        record.setSessionTime(submitDTO.getSessionTime());
        record.setSubmittedTime(LocalDateTime.now());
        
        return this.save(record);
    }

    @Override
    public List<EmojiHistoryVO> getEmojiHistory(Long userId, Long courseId, LocalDate date) {
        // 生成匿名用户ID来查询自己的历史记录
        String anonymousUserId = AnonymousIdUtil.generateAnonymousId(userId, courseId);
        
        LocalDateTime startTime = date.atStartOfDay();
        LocalDateTime endTime = date.plusDays(1).atStartOfDay();
        
        List<EmojiRecord> records = this.baseMapper.selectByCourseAndTime(courseId, startTime, endTime);
        
        List<EmojiHistoryVO> result = new ArrayList<>();
        for (EmojiRecord record : records) {
            if (record.getAnonymousUserId().equals(anonymousUserId)) {
                EmojiHistoryVO vo = new EmojiHistoryVO();
                BeanUtils.copyProperties(record, vo);
                // 这里可以设置课程名称等额外信息
                result.add(vo);
            }
        }
        
        return result;
    }

    @Override
    public EmojiStatisticsVO getCourseStatistics(Long courseId, LocalDate startDate, LocalDate endDate) {
        LocalDateTime startTime = startDate.atStartOfDay();
        LocalDateTime endTime = endDate.plusDays(1).atStartOfDay();
        
        // 查询该时间段内的表情记录
        List<EmojiRecord> records = this.baseMapper.selectByCourseAndTime(courseId, startTime, endTime);
        
        // 统计表情数量
        Map<String, Long> emojiCounts = new HashMap<>();
        for (EmojiRecord record : records) {
            emojiCounts.merge(record.getEmojiType(), 1L, Long::sum);
        }
        
        // 计算百分比
        long total = records.size();
        Map<String, Double> emojiPercentages = new HashMap<>();
        for (Map.Entry<String, Long> entry : emojiCounts.entrySet()) {
            double percentage = total > 0 ? (entry.getValue() * 100.0 / total) : 0.0;
            emojiPercentages.put(entry.getKey(), Math.round(percentage * 100.0) / 100.0);
        }
        
        EmojiStatisticsVO statistics = new EmojiStatisticsVO();
        statistics.setTotalRecords(total);
        statistics.setEmojiCounts(emojiCounts);
        statistics.setEmojiPercentages(emojiPercentages);
        
        return statistics;
    }

    @Override
    public List<EmojiStatisticsVO> getTeacherCourseStatistics(Long teacherId, LocalDate startDate, LocalDate endDate) {
        // 这里需要先查询教师的所有课程，然后对每个课程进行统计
        // 暂时返回空列表，后续可以扩展
        return new ArrayList<>();
    }
}