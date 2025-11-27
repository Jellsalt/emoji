package com.emoji.admin.service;

import com.emoji.admin.feign.EmojiFeignClient;
import com.emoji.admin.feign.UserFeignClient;
import com.emoji.common.response.Result;
import com.emoji.common.vo.EmojiStatisticsVO;
import com.emoji.common.vo.SystemOverviewVO;
import com.emoji.common.vo.UserVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// 移除 @Slf4j 注解，手动创建 Logger
@Service
public class AdminService {

    private static final Logger log = LoggerFactory.getLogger(AdminService.class);

    @Autowired
    private UserFeignClient userFeignClient;

    @Autowired
    private EmojiFeignClient emojiFeignClient;

    /**
     * 获取所有用户列表
     */
    public List<UserVO> getAllUsers() {
        try {
            log.info("调用用户服务获取所有用户列表");
            Result<List<UserVO>> result = userFeignClient.getAllUsers();
            if (result != null && result.getCode() == 200 && result.getData() != null) {
                log.info("成功获取用户列表，数量: {}", result.getData().size());
                return result.getData();
            } else {
                log.warn("获取用户列表失败，返回空列表");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            log.error("调用用户服务失败: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    /**
     * 根据角色获取用户
     */
    public List<UserVO> getUsersByRole(String role) {
        try {
            log.info("根据角色查询用户: {}", role);
            Result<List<UserVO>> result = userFeignClient.getUsersByRole(role);
            if (result != null && result.getCode() == 200 && result.getData() != null) {
                log.info("成功获取{}用户，数量: {}", role, result.getData().size());
                return result.getData();
            } else {
                log.warn("获取{}用户失败，返回空列表", role);
                return new ArrayList<>();
            }
        } catch (Exception e) {
            log.error("调用用户服务按角色查询失败: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    /**
     * 获取课程表情统计
     */
    public EmojiStatisticsVO getCourseStatistics(Long courseId, LocalDate startDate, LocalDate endDate) {
        try {
            log.info("获取课程统计: courseId={}, startDate={}, endDate={}", courseId, startDate, endDate);
            Result<EmojiStatisticsVO> result = emojiFeignClient.getCourseStatistics(courseId, startDate, endDate);
            if (result != null && result.getCode() == 200 && result.getData() != null) {
                log.info("成功获取课程统计，总记录数: {}", result.getData().getTotalRecords());
                return result.getData();
            } else {
                log.warn("获取课程统计失败，返回空统计");
                return createEmptyStatistics();
            }
        } catch (Exception e) {
            log.error("调用表情服务获取课程统计失败: {}", e.getMessage(), e);
            return createEmptyStatistics();
        }
    }

    /**
     * 获取教师课程统计
     */
    public List<EmojiStatisticsVO> getTeacherStatistics(Long teacherId, LocalDate startDate, LocalDate endDate) {
        try {
            log.info("获取教师统计: teacherId={}, startDate={}, endDate={}", teacherId, startDate, endDate);
            Result<List<EmojiStatisticsVO>> result = emojiFeignClient.getTeacherStatistics(teacherId, startDate,
                    endDate);
            if (result != null && result.getCode() == 200 && result.getData() != null) {
                log.info("成功获取教师统计，课程数量: {}", result.getData().size());
                return result.getData();
            } else {
                log.warn("获取教师统计失败，返回空列表");
                return new ArrayList<>();
            }
        } catch (Exception e) {
            log.error("调用表情服务获取教师统计失败: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    /**
     * 获取系统统计概览
     */
    public SystemOverviewVO getSystemOverview() {
        SystemOverviewVO overview = new SystemOverviewVO();

        try {
            log.info("开始生成系统概览");

            // 获取用户统计
            List<UserVO> allUsers = getAllUsers();
            long studentCount = allUsers.stream()
                    .filter(u -> u.getRole() != null && "STUDENT".equals(u.getRole()))
                    .count();
            long teacherCount = allUsers.stream()
                    .filter(u -> u.getRole() != null && "TEACHER".equals(u.getRole()))
                    .count();

            overview.setTotalUsers(allUsers.size());
            overview.setStudentCount((int) studentCount);
            overview.setTeacherCount((int) teacherCount);

            // 获取今日提交数（简化版，实际可以从数据库查询）
            int todaySubmissions = getTodaySubmissionsCount();
            overview.setTodaySubmissions(todaySubmissions);

            // 活跃课程数（简化版）
            int activeCourses = getActiveCoursesCount();
            overview.setActiveCourses(activeCourses);

            log.info("系统概览生成完成: 总用户={}, 学生={}, 教师={}, 活跃课程={}, 今日提交={}",
                    overview.getTotalUsers(), overview.getStudentCount(),
                    overview.getTeacherCount(), overview.getActiveCourses(),
                    overview.getTodaySubmissions());

        } catch (Exception e) {
            log.error("生成系统概览失败: {}", e.getMessage(), e);
            // 设置默认值
            overview.setTotalUsers(0);
            overview.setStudentCount(0);
            overview.setTeacherCount(0);
            overview.setActiveCourses(0);
            overview.setTodaySubmissions(0);
        }

        return overview;
    }

    /**
     * 获取今日提交数（简化实现）
     */
    private int getTodaySubmissionsCount() {
        try {
            // 这里可以调用表情服务获取今日统计
            // 暂时返回模拟数据
            return 5; // 模拟数据
        } catch (Exception e) {
            log.warn("获取今日提交数失败，使用默认值");
            return 0;
        }
    }

    /**
     * 获取活跃课程数（简化实现）
     */
    private int getActiveCoursesCount() {
        try {
            // 这里可以从数据库或课程服务获取
            // 暂时返回模拟数据
            return 2; // 模拟数据
        } catch (Exception e) {
            log.warn("获取活跃课程数失败，使用默认值");
            return 0;
        }
    }

    /**
     * 创建空的统计对象
     */
    private EmojiStatisticsVO createEmptyStatistics() {
        EmojiStatisticsVO statistics = new EmojiStatisticsVO();
        statistics.setTotalRecords(0L);
        statistics.setEmojiCounts(new java.util.HashMap<>());
        statistics.setEmojiPercentages(new java.util.HashMap<>());
        return statistics;
    }

    /**
     * 搜索用户
     */
    public List<UserVO> searchUsers(String keyword) {
        try {
            log.info("搜索用户: {}", keyword);
            List<UserVO> allUsers = getAllUsers();

            if (keyword == null || keyword.trim().isEmpty()) {
                return allUsers;
            }

            String searchTerm = keyword.toLowerCase().trim();
            return allUsers.stream()
                    .filter(user -> (user.getUsername() != null
                            && user.getUsername().toLowerCase().contains(searchTerm)) ||
                            (user.getRealName() != null && user.getRealName().toLowerCase().contains(searchTerm)) ||
                            (user.getStudentId() != null && user.getStudentId().toLowerCase().contains(searchTerm)) ||
                            (user.getRole() != null && user.getRole().toLowerCase().contains(searchTerm)))
                    .collect(java.util.stream.Collectors.toList());

        } catch (Exception e) {
            log.error("搜索用户失败: {}", e.getMessage(), e);
            return new ArrayList<>();
        }
    }

    /**
     * 获取用户详情
     */
    public UserVO getUserDetail(Long userId) {
        try {
            log.info("获取用户详情: userId={}", userId);
            List<UserVO> allUsers = getAllUsers();
            return allUsers.stream()
                    .filter(user -> userId.equals(user.getId()))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            log.error("获取用户详情失败: {}", e.getMessage(), e);
            return null;
        }
    }
}