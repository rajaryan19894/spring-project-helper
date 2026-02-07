package com.googne.bot.project.builder.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "")
public record ProjectBuilderProperties(
        Project project,
        Packages packages,
        Naming naming,
        Rest rest,
        Persistence persistence
) {

    public record Project(
            String path,
            String name,
            String sourceRoot,
            String basePackage
    ) {
    }

    public record Packages(
            String model,
            String controller,
            String service,
            String serviceImpl, // map "service-impl" in YAML
            String repository,
            String mapper,
            String dto,
            String validator
    ) {
    }

    public record Naming(
            Suffix suffix
    ) {
        public record Suffix(
                String controller,
                String service,
                String serviceImpl,
                String repository,
                String dtoRequest,
                String dtoResponse,
                String mapper,
                String validator
        ) {
        }
    }

    public record Rest(
            boolean basePathInclude,
            String basePath,
            boolean pluralizeEndpoints
    ) {
    }

    public record Persistence(
            String idType,
            String repositoryType
    ) {
    }
}