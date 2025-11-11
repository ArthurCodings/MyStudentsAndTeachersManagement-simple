package com.example.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通用响应结果类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private Integer code; // 状态码，1表示成功，0表示失败
    private String msg; // 提示信息
    private T data; // 数据
    
    /**
     * 成功返回结果
     * @param data 返回的数据
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(1, "success", data);
    }
    
    /**
     * 成功返回结果
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> Result<T> success() {
        return new Result<>(1, "success", null);
    }
    
    /**
     * 失败返回结果
     * @param message 错误信息
     * @param <T> 数据类型
     * @return 响应结果
     */
    public static <T> Result<T> error(String message) {
        return new Result<>(0, message, null);
    }
}