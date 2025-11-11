package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan//扫描Servlet、Filter、Listener，开启对filter组件的支持（目前另外两个并没有用到，且目前并不常用）
@SpringBootApplication
public class MyStudentManageApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(MyStudentManageApplication.class, args);
    }
    
}
