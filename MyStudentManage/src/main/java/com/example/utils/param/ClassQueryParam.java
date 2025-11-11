package com.example.utils.param;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class ClassQueryParam {
    private String name;
    private String headTeacher;
    private String status;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}