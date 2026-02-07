package com.googne.bot.project.builder.mapper;


import com.googne.bot.project.builder.config.properties.Generator;
import com.googne.bot.project.builder.dto.GeneratorRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GeneratorMapper {
    Generator fromDTO(GeneratorRequest request);
}
