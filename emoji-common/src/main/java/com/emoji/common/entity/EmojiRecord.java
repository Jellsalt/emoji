package com.emoji.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("emoji_record")
public class EmojiRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String anonymousUserId; // 匿名用户ID
    private Long courseId;
    private String emojiType; // HAPPY, SAD, CONFUSED, etc.
    private LocalDateTime sessionTime;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime submittedTime;
}