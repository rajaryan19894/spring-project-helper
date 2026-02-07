package com.googne.bot.project.builder.strategy.base;


import com.googne.bot.project.builder.dto.GeneratorResponse;

public interface GeneratorStrategy {
    boolean supports(GenerationContext context);

    GeneratorResponse generate(GenerationContext context);
}
