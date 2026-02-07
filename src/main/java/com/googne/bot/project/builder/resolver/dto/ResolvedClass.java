package com.googne.bot.project.builder.resolver.dto;

import com.googne.bot.project.builder.resolver.ClassRole;
import lombok.Builder;

import static com.googne.bot.project.builder.util.CommonUtil.toLowerCamelCase;

@Builder
public record ResolvedClass(
        ClassRole classRole,
        String className,
        String packageName,
        String sourcePath,

        String idFieldName,
        String idType
) {
    public String entityVar() {
        return toLowerCamelCase(className);
    }

}
