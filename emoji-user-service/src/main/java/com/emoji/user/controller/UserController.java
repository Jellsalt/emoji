package com.emoji.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.emoji.common.dto.LoginDTO;
import com.emoji.common.dto.PasswordChangeDTO;
import com.emoji.common.entity.User;
import com.emoji.common.response.Result;
import com.emoji.common.vo.UserVO;
import com.emoji.user.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

// 移除 @Slf4j，手动创建 logger
@RestController
@RequestMapping("/user")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<UserVO> login(@Validated @RequestBody LoginDTO loginDTO) {
        UserVO userVO = userService.login(loginDTO);
        return Result.success(userVO);
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<UserVO> register(@Validated @RequestBody User user) {
        UserVO userVO = userService.register(user);
        return Result.success(userVO);
    }

    /**
     * 修改密码
     */
    @PostMapping("/change-password")
    public Result<Boolean> changePassword(
            @RequestHeader("X-User-Id") Long userId,
            @Validated @RequestBody PasswordChangeDTO passwordChangeDTO) {
        boolean success = userService.changePassword(userId, passwordChangeDTO);
        return Result.success(success);
    }

    /**
     * 获取用户信息 - 支持用户名或用户ID
     */
    @GetMapping("/info")
    public Result<UserVO> getUserInfo(@RequestHeader("X-User-Id") String userIdentifier) {
        User user;

        // 先尝试解析为 Long（用户ID）
        try {
            Long userId = Long.parseLong(userIdentifier);
            user = userService.getById(userId);
        } catch (NumberFormatException e) {
            // 如果不是数字，就当作用户名处理
            user = userService.getByUsername(userIdentifier);
        }

        if (user == null) {
            return Result.error("用户不存在");
        }

        UserVO userVO = new UserVO();
        userVO.setId(user.getId());
        userVO.setUsername(user.getUsername());
        userVO.setRole(user.getRole());
        userVO.setRealName(user.getRealName());
        userVO.setStudentId(user.getStudentId());

        return Result.success(userVO);
    }

    /**
     * 检查用户名是否存在
     */
    @GetMapping("/check-username")
    public Result<Boolean> checkUsernameExists(
            @RequestParam String username,
            @RequestParam(required = false) Long excludeId) {
        boolean exists = userService.isUsernameExists(username, excludeId);
        return Result.success(exists);
    }

    /**
     * 获取所有用户列表（管理员使用）
     */
    @GetMapping("/list")
    public Result<List<UserVO>> getAllUsers() {
        List<User> users = userService.list();
        List<UserVO> userVOs = users.stream().map(user -> {
            UserVO vo = new UserVO();
            vo.setId(user.getId());
            vo.setUsername(user.getUsername());
            vo.setRole(user.getRole());
            vo.setRealName(user.getRealName());
            vo.setStudentId(user.getStudentId());
            return vo;
        }).collect(java.util.stream.Collectors.toList());
        return Result.success(userVOs);
    }

    /**
     * 根据角色查询用户
     */
    @GetMapping("/list-by-role")
    public Result<List<UserVO>> getUsersByRole(@RequestParam String role) {
        com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User> queryWrapper = new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>();
        queryWrapper.eq("role", role);
        List<User> users = userService.list(queryWrapper);

        List<UserVO> userVOs = users.stream().map(user -> {
            UserVO vo = new UserVO();
            vo.setId(user.getId());
            vo.setUsername(user.getUsername());
            vo.setRole(user.getRole());
            vo.setRealName(user.getRealName());
            vo.setStudentId(user.getStudentId());
            return vo;
        }).collect(java.util.stream.Collectors.toList());
        return Result.success(userVOs);
    }
}