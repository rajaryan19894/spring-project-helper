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
@Order(2)
public class DtoResponseGeneratorStrategy extends AbstractGeneratorStrategy {
    private static final String TEMPLATE_NAME = "dto-response.ftl";

    public DtoResponseGeneratorStrategy(
            TemplateRenderer renderer,
            FilePathResolver filePathResolver,
            ProjectBuilderProperties properties
    ) {
        super(renderer, filePathResolver, properties);
    }

    @Override
    public boolean supports(GenerationContext context) {
        return context.generateFlag().dto();
    }

    @Override
    protected StrategyTarget getTarget() {
        return StrategyTarget
                .builder()
                .classSuffix(properties.naming().suffix().dtoResponse())
                .packageName(properties.packages().dto())
                .templateName(TEMPLATE_NAME)
                .build();
    }
}
