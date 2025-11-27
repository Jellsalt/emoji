package com.emoji.common.vo;

import lombok.Data;

@Data
public class SystemOverviewVO {
    private Integer totalUsers; // 总用户数
    private Integer studentCount; // 学生数量
    private Integer teacherCount; // 教师数量
    private Integer activeCourses; // 活跃课程数
    private Integer todaySubmissions; // 今日提交数
}
