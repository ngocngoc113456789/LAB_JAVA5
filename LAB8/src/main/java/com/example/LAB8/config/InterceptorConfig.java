package com.example.LAB8.config;

import com.example.LAB8.interceptor.AuthInterceptor;
import com.example.LAB8.interceptor.LogInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {
    @Autowired
    AuthInterceptor authInterceptor;

    @Autowired
    LogInterceptor logInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Đăng ký AuthInterceptor
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/admin/**", "/account/**", "/order/**");
        // .excludePathPatterns("/admin/home/index"); <--- XÓA HOẶC COMMENT DÒNG NÀY LẠI

        // Đăng ký LogInterceptor
        registry.addInterceptor(logInterceptor)
                .addPathPatterns("/admin/**", "/account/**", "/order/**");
    }
}