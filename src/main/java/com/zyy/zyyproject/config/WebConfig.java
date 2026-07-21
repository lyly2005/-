package com.zyy.zyyproject.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    public void addCorsMappings(CorsRegistry registry) {
        //addMapping()配置哪些请求允许跨域
        registry.addMapping("/**")
                //配置哪些网站来源的请求允许跨域
                .allowedOrigins("*")
                //所有method都允许跨域
                .allowedMethods("*")
                //所有的header都允许跨域
                .allowedHeaders("*")
                //是否认证:不允许认证
                .allowCredentials(false).maxAge(3600);
    }
}
