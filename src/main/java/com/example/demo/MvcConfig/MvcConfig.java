package com.example.demo.MvcConfig;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Maps the root URL ("/") to the view named "index", which Thymeleaf resolves to index.html
    	
        registry.addViewController("/").setViewName("chat");
    }
}
