package com.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {
    private Integer id;
    private String name;
    private String username;
    private String password;
    private String image;
    private Integer gender;
    private Integer age;
    private String college;
    private String phone;
    private String position;
    private Integer salary;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
}
