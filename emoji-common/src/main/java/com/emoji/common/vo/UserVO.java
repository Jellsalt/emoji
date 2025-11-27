package com.emoji.common.vo;

import lombok.Data;

@Data
public class UserVO {
    private Long id;
    private String username;
    private String role;
    private String realName;
    private String studentId;
    private String token; // 添加 token 字段
}