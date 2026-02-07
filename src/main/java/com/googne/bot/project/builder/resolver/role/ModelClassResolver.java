package com.googne.bot.project.builder.resolver.role;

import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.resolver.AbstractSourceClassResolver;
import com.googne.bot.project.builder.resolver.ClassRole;
import com.googne.bot.project.builder.resolver.dto.IdField;
import com.googne.bot.project.builder.resolver.dto.ResolvedClass;
import com.googne.bot.project.builder.resolver.extractor.BaseEntityIdResolver;
import com.googne.bot.project.builder.resolver.extractor.IdFieldExtractor;
import com.googne.bot.project.builder.resolver.extractor.IdFieldScanner;
import com.googne.bot.project.builder.resolver.validator.EntityValidator;
import com.googne.bot.project.builder.util.FilePathResolver;
import com.googne.bot.project.builder.util.SourceFileLinesReader;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class ModelClassResolver extends AbstractSourceClassResolver {
    private final EntityValidator entityValidator;
    private final IdFieldExtractor idExtractor;

    public ModelClassResolver(
            ProjectBuilderProperties properties,
            FilePathResolver pathResolver,
            IdFieldScanner scanner,
            BaseEntityIdResolver baseResolver) {
        super(properties, pathResolver);
        this.entityValidator = new EntityValidator();
        this.idExtractor = new IdFieldExtractor(scanner, baseResolver);
    }

    @Override
    public ClassRole supports() {
        return ClassRole.MODEL;
    }

    @Override
    public Optional<ResolvedClass> resolve(String className) {

        Path sourceFile = findSourceFile(className)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Model class '" + className + "' not found"
                        )
                );
        List<String> lines = SourceFileLinesReader.read(sourceFile);

        entityValidator.validate(lines, className);
        IdField id = idExtractor.extract(lines, className);

        ResolvedClass base = extract(sourceFile)
                .orElseThrow(() ->
                        new IllegalStateException("Failed to read model source")
                );

        return Optional.of(
                ResolvedClass.builder()
                        .classRole(ClassRole.MODEL)
                        .className(base.className())
                        .packageName(base.packageName())
                        .sourcePath(base.sourcePath())
                        .idFieldName(id.fieldName())
                        .idType(id.type())
                        .build()
        );
    }
}
