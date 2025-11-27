package com.emoji.export.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class ExportRequestDTO {
    private Long courseId;
    private String role;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")  
    private LocalDate endDate;
    
    private String format; // CSV, EXCEL
    private String exportType; // EMOJI, USER, STATISTICS
}