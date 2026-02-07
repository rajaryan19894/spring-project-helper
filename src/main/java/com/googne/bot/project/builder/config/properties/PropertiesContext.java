package com.googne.bot.project.builder.config.properties;

public record PropertiesContext(
        ProjectBuilderProperties properties,
        Generator generator
) {

    public String modelClass() {
        return generator.input().modelClass();
    }


    public ProjectBuilderProperties.Project project() {
        return properties.project();
    }

    public ProjectBuilderProperties.Packages packages() {
        return properties.packages();
    }

    public ProjectBuilderProperties.Naming naming() {
        return properties.naming();
    }

    public ProjectBuilderProperties.Rest rest() {
        return properties.rest();
    }

    public ProjectBuilderProperties.Persistence persistence() {
        return properties.persistence();
    }

    public Generator generator() {
        return generator;
    }
}

