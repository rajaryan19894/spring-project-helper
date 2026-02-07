package com.googne.bot.project.builder.util;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import lombok.RequiredArgsConstructor;

import java.nio.file.Path;
import java.nio.file.Paths;

@RequiredArgsConstructor
public class FilePathResolver {
    private final ProjectBuilderProperties properties;

    public Path resolveSourceRoot() {
        return Paths.get(
                properties.project().path(),
                properties.project().name(),
                properties.project().sourceRoot()
        );
    }

    public Path resolvePackagePath(String subPackage) {
        String basePackagePath = properties.project()
                .basePackage()
                .replace(".", "/");

        String subPackagePath = subPackage.replace(".", "/");

        return resolveSourceRoot()
                .resolve(basePackagePath)
                .resolve(subPackagePath);
    }

    public Path resolveJavaFilePath(String subPackage, String className) {
        return resolvePackagePath(subPackage)
                .resolve(className + ".java");
    }
}
