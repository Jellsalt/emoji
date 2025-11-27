package com.emoji.admin.controller;

import com.emoji.admin.service.AdminService;
import com.emoji.common.response.Result;
import com.emoji.common.vo.EmojiStatisticsVO;
import com.emoji.common.vo.SystemOverviewVO;
import com.emoji.common.vo.UserVO; // 确保这行存在
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    /**
     * 获取系统概览
     */
    @GetMapping("/overview")
    public Result<SystemOverviewVO> getSystemOverview() {
        SystemOverviewVO overview = adminService.getSystemOverview();
        return Result.success(overview);
    }

    /**
     * 获取所有用户列表
     */
    @GetMapping("/users")
    public Result<List<UserVO>> getAllUsers() {
        List<UserVO> users = adminService.getAllUsers();
        return Result.success(users);
    }

    /**
     * 根据角色获取用户
     */
    @GetMapping("/users/by-role")
    public Result<List<UserVO>> getUsersByRole(@RequestParam String role) {
        List<UserVO> users = adminService.getUsersByRole(role);
        return Result.success(users);
    }

    /**
     * 获取课程统计
     */
    @GetMapping("/statistics/course")
    public Result<EmojiStatisticsVO> getCourseStatistics(
            @RequestParam Long courseId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {

        EmojiStatisticsVO statistics = adminService.getCourseStatistics(courseId, startDate, endDate);
        return Result.success(statistics);
    }

    /**
     * 获取教师统计
     */
    @GetMapping("/statistics/teacher")
    public Result<List<EmojiStatisticsVO>> getTeacherStatistics(
            @RequestParam Long teacherId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {

        List<EmojiStatisticsVO> statistics = adminService.getTeacherStatistics(teacherId, startDate, endDate);
        return Result.success(statistics);
    }

    /**
     * 搜索用户
     */
    @GetMapping("/users/search")
    public Result<List<UserVO>> searchUsers(@RequestParam(required = false) String keyword) {
        List<UserVO> users = adminService.searchUsers(keyword);
        return Result.success(users);
    }

    /**
     * 获取用户详情
     */
    @GetMapping("/users/{userId}")
    public Result<UserVO> getUserDetail(@PathVariable Long userId) {
        UserVO user = adminService.getUserDetail(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public Result<String> health() {
        return Result.success("Admin Service is running");
    }
}