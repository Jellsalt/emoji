package com.emoji.common.constant;

public class JwtConstant {
    public static final String JWT_SECRET = "emoji-secret-key";
    public static final long EXPIRATION_TIME = 7 * 24 * 60 * 60 * 1000; // 7天
    public static final String TOKEN_HEADER = "Authorization";
    public static final String TOKEN_PREFIX = "Bearer ";
}