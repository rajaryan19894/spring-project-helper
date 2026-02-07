package com.googne.bot.project.builder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ProjectBuilderApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProjectBuilderApplication.class, args);
    }
}
//Owner avatar
//spring-project-builder