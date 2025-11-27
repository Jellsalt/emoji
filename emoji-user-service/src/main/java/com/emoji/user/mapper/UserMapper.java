package com.emoji.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.emoji.common.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    
    @Select("SELECT * FROM user WHERE username = #{username}")
    User selectByUsername(@Param("username") String username);
    
    @Select("SELECT COUNT(*) FROM user WHERE username = #{username} AND id != #{id}")
    int countByUsernameExcludeId(@Param("username") String username, @Param("id") Long id);
}