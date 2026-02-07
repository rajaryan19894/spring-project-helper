package com.googne.bot.project.builder.config.properties;

public record Generator(
        Input input
) {
    public record Input(
            String modelClass,
            Generate generate
    ) {
        public record Generate(
                boolean controller,
                boolean service,
                boolean serviceImpl,
                boolean repository,
                boolean dto,
                boolean mapper,
                boolean validator
        ) {
        }
    }
}
