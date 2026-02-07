package com.googne.bot.project.builder.strategy.base;

import lombok.Builder;

@Builder
public record StrategyTarget(
        String classSuffix,
        String packageName,
        String templateName
) {
}