package com.googne.bot.project.builder.resolver.validator;

import java.util.List;

public class EntityValidator {
    public void validate(List<String> lines, String className) {
        boolean hasEntityImport = lines.stream().anyMatch(
                l -> l.contains("import jakarta.persistence.Entity") ||
                        l.contains("import javax.persistence.Entity") ||
                        l.contains("import jakarta.persistence.*") ||
                        l.contains("import javax.persistence.*")
        );

        boolean hasEntityAnnotation = lines.stream().anyMatch(
                l -> l.trim().startsWith("@Entity")
        );

        if (!hasEntityImport || !hasEntityAnnotation) {
            throw new IllegalArgumentException(
                    "Class '" + className + "' must be annotated with @Entity"
            );
        }
    }
}
