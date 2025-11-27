package com.emoji.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("course")
public class Course {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String courseCode;
    private String courseName;
    private Long teacherId;
    private String semester;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdTime;
}