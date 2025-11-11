package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class College {
    private Integer id;
    private String name;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
}
