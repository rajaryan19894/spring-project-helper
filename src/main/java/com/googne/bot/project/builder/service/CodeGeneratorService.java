package com.googne.bot.project.builder.service;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.config.properties.PropertiesContext;
import com.googne.bot.project.builder.dto.GeneratorResponse;
import com.googne.bot.project.builder.engine.ClassResolverEngine;
import com.googne.bot.project.builder.engine.CodeGeneratorEngine;
import com.googne.bot.project.builder.resolver.ClassRole;
import com.googne.bot.project.builder.resolver.dto.ResolvedClass;
import com.googne.bot.project.builder.strategy.base.GenerationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CodeGeneratorService {
    private final CodeGeneratorEngine engine;
    private final ProjectBuilderProperties properties;
    private final ClassResolverEngine classResolver;

    public List<GeneratorResponse> generateClass(PropertiesContext propertiesContext) {
        ResolvedClass model = classResolver.resolve(
                ClassRole.MODEL,
                propertiesContext.modelClass()
        );

        GenerationContext context = GenerationContext.builder()
                .modelClass(propertiesContext.modelClass())
                .modelPackage(model.packageName())
                .basePackage(properties.project().basePackage())
                .properties(propertiesContext)
                .build();

        return engine.generate(context);
    }
}
