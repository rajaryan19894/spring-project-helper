package com.googne.bot.project.builder.resolver;

import com.googne.bot.project.builder.resolver.dto.ResolvedClass;

import java.util.Optional;

public interface ClassRoleResolver {
    ClassRole supports();

    Optional<ResolvedClass> resolve(String className);
}
