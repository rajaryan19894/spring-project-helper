package com.googne.bot.project.builder.strategy.base;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.dto.GeneratorResponse;
import com.googne.bot.project.builder.renderer.TemplateRenderer;
import com.googne.bot.project.builder.util.FilePathResolver;
import lombok.extern.slf4j.Slf4j;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.googne.bot.project.builder.strategy.base.GenerationStatus.ALREADY_EXIST;
import static com.googne.bot.project.builder.strategy.base.GenerationStatus.CREATED;

@Slf4j
public abstract class AbstractGeneratorStrategy implements GeneratorStrategy {

    protected final TemplateRenderer renderer;
    protected final FilePathResolver filePathResolver;
    protected final ProjectBuilderProperties properties;

    protected AbstractGeneratorStrategy(
            TemplateRenderer renderer,
            FilePathResolver filePathResolver,
            ProjectBuilderProperties properties
    ) {
        this.renderer = renderer;
        this.filePathResolver = filePathResolver;
        this.properties = properties;
    }

    protected abstract StrategyTarget getTarget();

    @Override
    public GeneratorResponse generate(GenerationContext context) {
        StrategyTarget target = getTarget();

        String targetClassName = context.modelClass()
                + target.classSuffix();

        Path targetPath = filePathResolver.resolveJavaFilePath(
                target.packageName(),
                targetClassName
        );
        //dto.apple/AppleRequest

        Path targetClassPath = Paths.get(
                target.packageName(),
                targetClassName
        );

        GenerationStatus status;
        //Check if file already exists → skip generation if yes
        if (Files.exists(targetPath)) {
            status = ALREADY_EXIST;
        } else {
            renderer.render(target.templateName(), context, targetPath);
            log.info("Generated {} file: {}", getClass().getSimpleName(), targetPath.toAbsolutePath());
            status = CREATED;
        }

        return GeneratorResponse
                .builder()
                .className(targetClassName)
                .status(status)
                .isGenerated(status.isCreated())
                .filePath(targetClassPath.toString())
                .absolutePath(targetPath.toAbsolutePath().toString())
                .build();
    }
}
