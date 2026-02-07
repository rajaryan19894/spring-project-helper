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
@Order(3)
public class MapperGeneratorStrategy extends AbstractGeneratorStrategy {
    private static final String TEMPLATE_NAME = "mapper.ftl";

    public MapperGeneratorStrategy(
            TemplateRenderer renderer,
            FilePathResolver filePathResolver,
            ProjectBuilderProperties properties
    ) {
        super(renderer, filePathResolver, properties);
    }

    @Override
    public boolean supports(GenerationContext context) {
        return context.generateFlag().mapper();
    }

    @Override
    protected StrategyTarget getTarget() {
        return StrategyTarget
                .builder()
                .classSuffix(properties.naming().suffix().mapper())
                .packageName(properties.packages().mapper())
                .templateName(TEMPLATE_NAME)
                .build();
    }
}
