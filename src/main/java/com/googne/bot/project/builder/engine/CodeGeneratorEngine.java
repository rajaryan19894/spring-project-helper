package com.googne.bot.project.builder.engine;

import com.googne.bot.project.builder.dto.GeneratorResponse;
import com.googne.bot.project.builder.strategy.base.GenerationContext;
import com.googne.bot.project.builder.strategy.base.GeneratorStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class CodeGeneratorEngine {
    private final List<GeneratorStrategy> strategies;

    public List<GeneratorResponse> generate(GenerationContext context) {
        return strategies.stream()
                .filter(strategy -> strategy.supports(context))
                .map(strategy -> {
                    String strategyName = strategy.getClass().getSimpleName();

                    try {
                        // assume generate now returns GeneratorResponse
                        GeneratorResponse response = strategy.generate(context);

                        if (response.status().isCreated()) {
                            log.info("✅ Strategy {} executed successfully for model: {}", strategyName, context.modelClass());
                        } else {
                            log.warn("⚠️ Strategy {} skipped due to file already exists for {}: {}",
                                    strategyName, context.modelClass(), response.filePath());
                        }
                        return response;

                    } catch (Exception e) {
                        log.error("❌ Strategy {} failed for model: {}", strategyName, context.modelClass(), e);
                        // optionally create a failed response instead of throwing
                        return GeneratorResponse.exception(context.modelClass() + resolveTargetName(strategyName));
                    }
                })
                .toList();
    }

    private String resolveTargetName(String strategyName) {
        return strategyName.replace(
                "GeneratorStrategy", ""
        );
    }
}
