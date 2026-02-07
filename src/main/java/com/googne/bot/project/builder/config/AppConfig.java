package com.googne.bot.project.builder.config;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.engine.ClassResolverEngine;
import com.googne.bot.project.builder.engine.CodeGeneratorEngine;
import com.googne.bot.project.builder.renderer.FreeMarkerTemplateRenderer;
import com.googne.bot.project.builder.renderer.TemplateRenderer;
import com.googne.bot.project.builder.resolver.ClassRoleResolver;
import com.googne.bot.project.builder.resolver.extractor.BaseEntityIdResolver;
import com.googne.bot.project.builder.resolver.extractor.IdFieldScanner;
import com.googne.bot.project.builder.resolver.role.ModelClassResolver;
import com.googne.bot.project.builder.strategy.base.GeneratorStrategy;
import com.googne.bot.project.builder.util.FilePathResolver;
import freemarker.template.Configuration;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.List;

@AutoConfiguration
@EnableConfigurationProperties(ProjectBuilderProperties.class) // optional if you use scan
public class AppConfig {
    @Bean
    @ConditionalOnMissingBean
    public TemplateRenderer templateRenderer(Configuration configuration) {
        return new FreeMarkerTemplateRenderer(configuration);
    }

    @Bean
    public FilePathResolver pathResolver(ProjectBuilderProperties properties) {
        return new FilePathResolver(properties);
    }

    @Bean
    public CodeGeneratorEngine codeGeneratorEngine(
            List<GeneratorStrategy> strategies) {
        return new CodeGeneratorEngine(strategies);
    }

    @Bean
    public IdFieldScanner idFieldScanner() {
        return new IdFieldScanner();
    }

    @Bean
    public BaseEntityIdResolver baseEntityIdResolver(ProjectBuilderProperties properties) {
        return new BaseEntityIdResolver(properties);
    }

    @Bean
    public ClassRoleResolver modelClassResolver(
            ProjectBuilderProperties properties,
            FilePathResolver pathResolver,
            IdFieldScanner scanner,
            BaseEntityIdResolver baseResolver
    ) {
        return new ModelClassResolver(properties, pathResolver, scanner, baseResolver);
    }

    @Bean
    public ClassResolverEngine classResolver(List<ClassRoleResolver> resolvers) {
        return new ClassResolverEngine(resolvers);
    }
}
