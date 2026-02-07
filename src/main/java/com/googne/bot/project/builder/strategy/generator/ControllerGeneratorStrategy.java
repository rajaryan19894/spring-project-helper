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
@Order(99)
public class ControllerGeneratorStrategy extends AbstractGeneratorStrategy {
    private static final String TEMPLATE_NAME = "controller.ftl";

    public ControllerGeneratorStrategy(
            TemplateRenderer renderer,
            FilePathResolver filePathResolver,
            ProjectBuilderProperties properties
    ) {
        super(renderer, filePathResolver, properties);
    }

    @Override
    public boolean supports(GenerationContext context) {
        return context.generateFlag().controller();
    }

    @Override
    protected StrategyTarget getTarget() {
        return StrategyTarget
                .builder()
                .classSuffix(properties.naming().suffix().controller())
                .packageName(properties.packages().controller())
                .templateName(TEMPLATE_NAME)
                .build();
    }
}
