package com.googne.bot.project.builder.config.properties;

import com.googne.bot.project.builder.dto.GeneratorRequest;
import com.googne.bot.project.builder.mapper.GeneratorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GeneratorResolver {
    private final GeneratorMapper generatorMapper;

    public Generator resolve(GeneratorRequest request) {
        return generatorMapper.fromDTO(request);
    }
}

