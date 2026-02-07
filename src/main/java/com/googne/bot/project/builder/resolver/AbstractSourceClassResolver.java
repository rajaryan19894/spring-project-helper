package com.googne.bot.project.builder.resolver;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.resolver.dto.ResolvedClass;
import com.googne.bot.project.builder.util.FilePathResolver;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.stream.Stream;

@RequiredArgsConstructor
public abstract class AbstractSourceClassResolver implements ClassRoleResolver {
    protected final ProjectBuilderProperties properties;
    protected final FilePathResolver pathResolver;

    protected Optional<ResolvedClass> scan(String className) {
        return findSourceFile(className).flatMap(this::extract);
    }

    protected Optional<ResolvedClass> extract(Path javaFile) {
        try (Stream<String> lines = Files.lines(javaFile)) {
            return lines
                    .filter(l -> l.startsWith("package "))
                    .findFirst()
                    .map(pkg -> ResolvedClass.builder()
                            .className(javaFile.getFileName()
                                    .toString().replace(".java", ""))
                            .packageName(
                                    pkg.replace("package", "")
                                            .replace(";", "")
                                            .trim()
                            )
                            .sourcePath(javaFile.toString())
                            .build()
                    );
        } catch (IOException e) {
            return Optional.empty();
        }
    }

    protected Optional<Path> findSourceFile(String className) {
        Path root = pathResolver.resolveSourceRoot();

        try (Stream<Path> files = Files.walk(root)) {
            return files
                    .filter(p -> p.getFileName().toString()
                            .equals(className + ".java"))
                    .findFirst();
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to scan source directory for " + className, e
            );
        }
    }
}
