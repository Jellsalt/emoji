package com.emoji.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.emoji.common.entity.User;
import com.emoji.common.dto.LoginDTO;
import com.emoji.common.dto.PasswordChangeDTO;
import com.emoji.common.vo.UserVO;

public interface UserService extends IService<User> {
    
    /**
     * 用户登录
     */
    UserVO login(LoginDTO loginDTO);
    
    /**
     * 用户注册
     */
    UserVO register(User user);
    
    /**
     * 修改密码
     */
    boolean changePassword(Long userId, PasswordChangeDTO passwordChangeDTO);
    
    /**
     * 根据用户名查找用户
     */
    User getByUsername(String username);
    
    /**
     * 检查用户名是否存在
     */
    boolean isUsernameExists(String username, Long excludeId);
}
