package com.emoji.export.feign;

import com.emoji.common.response.Result;
import com.emoji.common.vo.EmojiStatisticsVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name = "emoji-service", url = "http://localhost:8082")
public interface EmojiFeignClient {
    
    @GetMapping("/emoji/statistics/course")
    Result<EmojiStatisticsVO> getCourseStatistics(
            @RequestParam("courseId") Long courseId,
            @RequestParam("startDate") LocalDate startDate,
            @RequestParam("endDate") LocalDate endDate);
}