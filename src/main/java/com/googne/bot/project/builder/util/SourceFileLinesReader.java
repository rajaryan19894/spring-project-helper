package com.googne.bot.project.builder.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public record SourceFileLinesReader() {
    public static List<String> read(Path sourceFile) {
        try {
            return Files.readAllLines(sourceFile);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to read source file " + sourceFile, e
            );
        }
    }
}
