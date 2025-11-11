package com.example.Filter;

import com.example.utils.JwtUtils;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 请求拦截器，用于拦截所有请求，判断请求头中是否包含token，如果包含，则解析token，如果解析失败，则返回401状态码的错误信息，如果解析成功，则放行
 */
@WebFilter(urlPatterns = "/*")//拦截所有请求
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;//转换类型
        HttpServletResponse response = (HttpServletResponse) servletResponse;//转换类型
        
        //1、获取请求路径
        String path = request.getRequestURI();//和URL的区别是：URL是完整的路径，请求路径是相对路径
        //2、判断是否是登录请求，如果包含/login，放行；如果不包含/login，则判断是否是图片请求，如果包含/image，则放行
        //同时放行学生登录请求 /student/login
        if(path.contains("/login") || path.contains("/image/") || path.equals("/student/login")){
            filterChain.doFilter(request, response);//放行
            return;
        }
        //3、获取请求头中的token
        String token = request.getHeader("token");
        //4、判断token是否为空，如果为空，返回401状态码的错误信息
        if(token == null || token.isEmpty()){
            response.setStatus(401);//设置状态码
            return;
        }
        //5、解析token，如果解析失败，返回401状态码的错误信息
        try {
            JwtUtils.parse(token);
        } catch (Exception e) {
            response.setStatus(401);//设置状态码
            return;
        }
        //6、解析成功，放行
        filterChain.doFilter(request, response);
    }
}
