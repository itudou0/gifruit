package com.weyon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 启动程序
 * 
 * @author weyon
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class WeYonApplication {
    public static void main(String[] args){
        SpringApplication.run(WeYonApplication.class, args);
        System.out.println("启动成功");
    }
}
