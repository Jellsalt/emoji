package com.emoji.common.vo;

import lombok.Data;
import java.util.Map;

@Data
public class EmojiStatisticsVO {
    private Long totalRecords;
    private Map<String, Long> emojiCounts; // 表情类型 -> 数量
    private Map<String, Double> emojiPercentages; // 表情类型 -> 百分比
    private String courseName; // 课程名称
    private String period; // 统计时间段
}