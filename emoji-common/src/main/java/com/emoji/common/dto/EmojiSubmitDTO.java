package com.emoji.common.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
public class EmojiSubmitDTO {
    @NotNull(message = "课程ID不能为空")
    private Long courseId;

    @NotBlank(message = "表情类型不能为空")
    private String emojiType;

    @NotNull(message = "课程时间不能为空")
    private LocalDateTime sessionTime;
}