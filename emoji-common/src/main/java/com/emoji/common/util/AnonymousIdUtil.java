package com.emoji.common.util;

import java.util.UUID;

public class AnonymousIdUtil {

    public static String generateAnonymousId(Long userId, Long courseId) {
        String raw = userId + "-" + courseId + "-" + System.currentTimeMillis();
        return UUID.nameUUIDFromBytes(raw.getBytes()).toString();
    }
}