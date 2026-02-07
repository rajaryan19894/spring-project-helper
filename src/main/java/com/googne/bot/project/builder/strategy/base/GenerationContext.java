package com.googne.bot.project.builder.strategy.base;

import com.googne.bot.project.builder.config.properties.Generator;
import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.config.properties.PropertiesContext;
import lombok.Builder;

import static com.googne.bot.project.builder.util.CommonUtil.toLowerCamelCase;

@Builder
public record GenerationContext(
        String modelClass,
        String modelPackage,
        String basePackage,
        PropertiesContext properties
) {
    public String entityVar() {
        return toLowerCamelCase(modelClass);
    }

    public Generator.Input.Generate generateFlag() {
        return properties().generator().input().generate();
    }
}