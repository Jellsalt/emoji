package com.emoji.admin.feign;

import com.emoji.common.response.Result;
import com.emoji.common.vo.EmojiStatisticsVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name = "emoji-service", url = "http://localhost:8082")
public interface EmojiFeignClient {

        /**
         * 获取课程统计
         */
        @GetMapping("/emoji/statistics/course")
        Result<EmojiStatisticsVO> getCourseStatistics(
                        @RequestParam("courseId") Long courseId, // 添加参数名
                        @RequestParam("startDate") LocalDate startDate, // 添加参数名
                        @RequestParam("endDate") LocalDate endDate); // 添加参数名

        /**
         * 获取教师统计
         */
        @GetMapping("/emoji/statistics/teacher")
        Result<List<EmojiStatisticsVO>> getTeacherStatistics(
                        @RequestParam("teacherId") Long teacherId, // 添加参数名
                        @RequestParam("startDate") LocalDate startDate, // 添加参数名
                        @RequestParam("endDate") LocalDate endDate); // 添加参数名
}