package com.googne.bot.project.builder.resolver.extractor;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.resolver.dto.IdField;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class BaseEntityIdResolver {
    private final ProjectBuilderProperties properties;

    public IdField resolveBaseId(List<String> lines, String className) {
        String extendsLine = lines.stream()
                .filter(l -> l.trim().startsWith("public class " + className) && l.contains("extends"))
                .findFirst()
                .orElse(null);

        if (extendsLine != null) {
            return new IdField(
                    "id", // default field name, can be configurable
                    properties.persistence().idType()
            );
        }
        return null;
    }
}
