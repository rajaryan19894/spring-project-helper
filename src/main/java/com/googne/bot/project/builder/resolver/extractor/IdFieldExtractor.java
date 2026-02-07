package com.googne.bot.project.builder.resolver.extractor;

import com.googne.bot.project.builder.resolver.dto.IdField;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class IdFieldExtractor {
    private final IdFieldScanner scanner;
    private final BaseEntityIdResolver baseResolver;

    public IdField extract(List<String> lines, String className) {

        return scanner.scanIdField(lines, className)
                .orElseGet(() -> {
                    IdField baseId = baseResolver.resolveBaseId(lines, className);
                    if (baseId != null) return baseId;

                    throw new IllegalArgumentException(
                            "No @Id field found in entity " + className +
                                    " and it does not extend a base entity"
                    );
                });
    }
}
