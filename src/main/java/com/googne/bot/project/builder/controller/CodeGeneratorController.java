package com.googne.bot.project.builder.controller;

import com.googne.bot.project.builder.config.properties.Generator;
import com.googne.bot.project.builder.config.properties.GeneratorResolver;
import com.googne.bot.project.builder.config.properties.ProjectBuilderProperties;
import com.googne.bot.project.builder.config.properties.PropertiesContext;
import com.googne.bot.project.builder.dto.GeneratorRequest;
import com.googne.bot.project.builder.dto.GeneratorResponse;
import com.googne.bot.project.builder.service.CodeGeneratorService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/generate/by")
public class CodeGeneratorController {
    private final ProjectBuilderProperties projectBuilderProperties;
    private final ProjectBuilderProperties properties;
    private final CodeGeneratorService codeGeneratorService;
    private final GeneratorResolver generatorResolver;

    @PostMapping("/config")
    public ResponseEntity<@NotNull List<GeneratorResponse>> generateClassByConfig(
            @RequestBody GeneratorRequest request) {
        Generator generator = generatorResolver.resolve(request);

        PropertiesContext context =
                new PropertiesContext(projectBuilderProperties, generator);

        return ResponseEntity.ok(codeGeneratorService.generateClass(context));
    }

}
