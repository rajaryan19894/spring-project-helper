package com.googne.bot.project.builder.engine;

import com.googne.bot.project.builder.resolver.ClassRole;
import com.googne.bot.project.builder.resolver.ClassRoleResolver;
import com.googne.bot.project.builder.resolver.dto.ResolvedClass;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class ClassResolverEngine {
    private final Map<ClassRole, ClassRoleResolver> resolvers;

    public ClassResolverEngine(List<ClassRoleResolver> resolvers) {
        this.resolvers = resolvers.stream()
                .collect(Collectors.toMap(
                        ClassRoleResolver::supports,
                        Function.identity()
                ));
    }

    public ResolvedClass resolve(ClassRole role, String className) {
        ClassRoleResolver resolver = resolvers.get(role);

        if (resolver == null) {
            throw new IllegalStateException(
                    "No resolver registered for " + role
            );
        }

        return resolver.resolve(className)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                role + " class '" + className + "' not found"
                        )
                );
    }
}
