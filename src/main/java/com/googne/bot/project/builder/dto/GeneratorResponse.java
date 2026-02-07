package com.googne.bot.project.builder.dto;

import com.googne.bot.project.builder.strategy.base.GenerationStatus;
import lombok.Builder;

@Builder
public record GeneratorResponse(
        String className,
        boolean isGenerated,
        GenerationStatus status,
        String filePath,
        String absolutePath
) {

    public static GeneratorResponse exception(String className) {
        return new GeneratorResponse(className, false, GenerationStatus.EXCEPTION, null, null);
    }
}
