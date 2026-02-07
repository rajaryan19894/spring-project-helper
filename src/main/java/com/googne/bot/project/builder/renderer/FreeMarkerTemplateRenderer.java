package com.googne.bot.project.builder.renderer;

import com.googne.bot.project.builder.strategy.base.GenerationContext;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.extern.slf4j.Slf4j;

import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public class FreeMarkerTemplateRenderer implements TemplateRenderer {
    private final Configuration configuration;

    public FreeMarkerTemplateRenderer(Configuration configuration) {
        this.configuration = configuration;
    }

    @Override
    public void render(
            String templateName,
            GenerationContext context,
            Path targetFile
    ) {
        try {
            Files.createDirectories(targetFile.getParent());

            Template template = configuration.getTemplate(templateName);

            try (Writer writer = Files.newBufferedWriter(targetFile)) {
                template.process(buildModel(context), writer);
            }

        } catch (Exception ex) {
            rollbackFileCreation(targetFile);

            throw new TemplateRenderException(
                    "Failed to render template '%s' to '%s'"
                            .formatted(templateName, targetFile),
                    ex
            );
        }
    }

    private void rollbackFileCreation(Path targetPath) {
        try {
            if (Files.exists(targetPath)) {
                Files.delete(targetPath);
                log.info("🧹 Rolled back: deleted partially created file {}", targetPath.toAbsolutePath());
            }
        } catch (Exception ex) {
            log.warn("⚠️ Failed to delete partially created file: {}", ex.getMessage());
        }
    }

    private Map<String, Object> buildModel(GenerationContext context) {
        Map<String, Object> model = new HashMap<>();

        model.put("Entity", context.modelClass());
        model.put("EntityPackage", context.modelPackage());
        model.put("entity", context.entityVar());

        model.put("basePackage",
                context.properties().project().basePackage());

        model.put("packages",
                context.properties().packages());

        model.put("naming",
                context.properties().naming());

        model.put("rest",
                context.properties().rest());

        model.put("persistence",
                context.properties().persistence());

        return model;
    }
}
