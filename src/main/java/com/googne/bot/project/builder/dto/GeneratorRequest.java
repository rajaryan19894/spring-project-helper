package com.googne.bot.project.builder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratorRequest {

    @NotNull
    private GeneratorInput input;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GeneratorInput {
        private String modelClass;
        private Generate generate;

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        public static class Generate {
            private Boolean controller;
            private Boolean service;
            private Boolean serviceImpl;
            private Boolean repository;
            private Boolean dto;
            private Boolean mapper;
            private Boolean validator;
        }
    }
}
