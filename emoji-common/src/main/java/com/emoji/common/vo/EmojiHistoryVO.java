package com.emoji.common.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class EmojiHistoryVO {
    private String emojiType;
    private LocalDateTime sessionTime;
    private LocalDateTime submittedTime;
    private String courseName;
    private String courseCode;
}