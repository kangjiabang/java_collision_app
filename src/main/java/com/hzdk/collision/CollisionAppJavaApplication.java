package com.hzdk.collision; // 请确保包名与你的项目结构匹配

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 应用程序的入口点。
 * {@code @SpringBootApplication} 是一个方便的注解，它本身添加了：
 * {@code @Configuration}, {@code @EnableAutoConfiguration}, 和 {@code @ComponentScan}。
 */
@SpringBootApplication
public class CollisionAppJavaApplication {

    /**
     * 应用程序的主方法，用于启动 Spring Boot 应用。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(CollisionAppJavaApplication.class, args);
    }

}