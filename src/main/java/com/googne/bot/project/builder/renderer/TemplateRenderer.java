package com.googne.bot.project.builder.renderer;

import com.googne.bot.project.builder.strategy.base.GenerationContext;

import java.nio.file.Path;

public interface TemplateRenderer {

    void render(
            String templateName,
            GenerationContext context,
            Path targetFile
    );
}
