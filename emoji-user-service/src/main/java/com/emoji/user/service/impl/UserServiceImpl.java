package com.emoji.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.emoji.common.dto.LoginDTO;
import com.emoji.common.dto.PasswordChangeDTO;
import com.emoji.common.entity.User;
import com.emoji.common.exception.BusinessException;
import com.emoji.common.util.JwtUtil;
import com.emoji.common.util.PasswordUtil;
import com.emoji.common.vo.UserVO;
import com.emoji.user.mapper.UserMapper;
import com.emoji.user.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

// 移除 @Slf4j，手动创建 logger
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public UserVO login(LoginDTO loginDTO) {
        // 根据用户名查找用户
        User user = this.getByUsername(loginDTO.getUsername());
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }
        
        // 验证密码
        if (!PasswordUtil.matches(loginDTO.getPassword(), user.getPassword(), user.getSalt())) {
            throw new BusinessException("用户名或密码错误");
        }
        
        // 生成 token
        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());
        
        // 返回用户信息
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        userVO.setToken(token);
        
        log.info("用户登录成功: {}", user.getUsername());
        return userVO;
    }

    @Override
    public UserVO register(User user) {
        // 验证用户名是否已存在
        if (this.isUsernameExists(user.getUsername(), null)) {
            throw new BusinessException("用户名已存在");
        }
        
        // 生成盐值并加密密码
        String salt = PasswordUtil.generateSalt();
        String encryptedPassword = PasswordUtil.encryptPassword(user.getPassword(), salt);
        
        user.setSalt(salt);
        user.setPassword(encryptedPassword);
        user.setCreatedTime(LocalDateTime.now());
        user.setUpdatedTime(LocalDateTime.now());
        
        // 保存用户
        boolean success = this.save(user);
        if (!success) {
            throw new BusinessException("用户注册失败");
        }
        
        // 生成 token
        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());
        
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        userVO.setToken(token);
        
        log.info("用户注册成功: {}", user.getUsername());
        return userVO;
    }

    @Override
    public boolean changePassword(Long userId, PasswordChangeDTO passwordChangeDTO) {
        User user = this.getById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        
        // 验证原密码
        if (!PasswordUtil.matches(passwordChangeDTO.getOldPassword(), user.getPassword(), user.getSalt())) {
            throw new BusinessException("原密码错误");
        }
        
        // 更新密码
        String encryptedPassword = PasswordUtil.encryptPassword(passwordChangeDTO.getNewPassword(), user.getSalt());
        user.setPassword(encryptedPassword);
        user.setUpdatedTime(LocalDateTime.now());
        
        return this.updateById(user);
    }

    @Override
    public User getByUsername(String username) {
        return this.baseMapper.selectByUsername(username);
    }

    @Override
    public boolean isUsernameExists(String username, Long excludeId) {
        if (excludeId == null) {
            User user = this.getByUsername(username);
            return user != null;
        } else {
            int count = this.baseMapper.countByUsernameExcludeId(username, excludeId);
            return count > 0;
        }
    }
}