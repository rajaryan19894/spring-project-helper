package com.googne.bot.project.builder.resolver.extractor;

import com.googne.bot.project.builder.resolver.dto.IdField;

import java.util.List;
import java.util.Optional;

public class IdFieldScanner {
    public Optional<IdField> scanIdField(List<String> lines, String className) {
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();

            if (line.startsWith("@EmbeddedId")) {
                throw new IllegalArgumentException(
                        "Composite keys (@EmbeddedId) are not supported yet for " + className
                );
            }

            if (line.startsWith("@Id")) {
                String fieldLine = findNextField(lines, i + 1, className);
                return Optional.of(parseField(fieldLine, className));
            }
        }
        return Optional.empty();
    }

    private String findNextField(List<String> lines, int start, String className) {
        for (int i = start; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (!line.isBlank() && !line.startsWith("@")) {
                return line;
            }
        }
        throw new IllegalStateException("No field found after @Id in " + className);
    }

    private IdField parseField(String fieldLine, String className) {
        String[] tokens = fieldLine
                .replace(";", "")
                .replace("private", "")
                .replace("protected", "")
                .replace("public", "")
                .trim()
                .split("\\s+");

        if (tokens.length < 2) {
            throw new IllegalStateException("Unable to parse @Id field for " + className);
        }

        return new IdField(tokens[1], tokens[0]);
    }
}
