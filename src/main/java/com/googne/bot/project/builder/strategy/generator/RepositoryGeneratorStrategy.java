package com.googne.bot.project.builder.strategy.generator;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.config.properties.PropertiesContext;
import com.googne.bot.project.builder.renderer.TemplateRenderer;
import com.googne.bot.project.builder.strategy.base.AbstractGeneratorStrategy;
import com.googne.bot.project.builder.strategy.base.GenerationContext;
import com.googne.bot.project.builder.strategy.base.StrategyTarget;
import com.googne.bot.project.builder.util.FilePathResolver;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(5)
public class RepositoryGeneratorStrategy extends AbstractGeneratorStrategy {
    private static final String TEMPLATE_NAME = "repository.ftl";

    public RepositoryGeneratorStrategy(
            TemplateRenderer renderer,
            FilePathResolver filePathResolver,
            ProjectBuilderProperties properties
    ) {
        super(renderer, filePathResolver, properties);
    }

    @Override
    public boolean supports(GenerationContext context) {
        return context.generateFlag().repository();
    }

    @Override
    protected StrategyTarget getTarget() {
        return StrategyTarget
                .builder()
                .classSuffix(properties.naming().suffix().repository())
                .packageName(properties.packages().repository())
                .templateName(TEMPLATE_NAME)
                .build();
    }
}
