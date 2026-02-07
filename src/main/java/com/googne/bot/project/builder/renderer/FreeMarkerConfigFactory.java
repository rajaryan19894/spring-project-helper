package com.googne.bot.project.builder.renderer;

import freemarker.template.Configuration;
import freemarker.template.TemplateExceptionHandler;

public record FreeMarkerConfigFactory() {
    public static Configuration create() {
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_32);

        cfg.setClassLoaderForTemplateLoading(
                FreeMarkerConfigFactory.class.getClassLoader(),
                "/templates"
        );

        cfg.setDefaultEncoding("UTF-8");
        cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
        cfg.setLogTemplateExceptions(false);
        cfg.setWrapUncheckedExceptions(true);
        cfg.setNamingConvention(Configuration.CAMEL_CASE_NAMING_CONVENTION);
        return cfg;
    }
}
