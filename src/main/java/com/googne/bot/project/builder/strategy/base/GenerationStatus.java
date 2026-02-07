package com.googne.bot.project.builder.strategy.base;

public enum GenerationStatus {
    CREATED,
    FAILED,
    EXCEPTION,
    ALREADY_EXIST;

    public boolean isCreated() {
        return this == CREATED;
    }
}
