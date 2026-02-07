package com.googne.bot.project.builder.util;

public class CommonUtil {
    public static boolean isValid(String str) {
        return str != null && !str.isEmpty();
    }

    public static String toCapitalSnakeCase(String str) {
        if (isValid(str)) {
            str = str.toUpperCase();
            str = str.replaceAll("-", "_");
        }

        return str;
    }

    public static String toLowerCamelCase(String str) {
        if (isValid(str)) {
            str = Character.toLowerCase(str.charAt(0)) + str.substring(1);
        }

        return str;
    }

    public static String appendDynamicPackage(String dynamicPkg, String entityClass) {
        if (!isValid(dynamicPkg)) return dynamicPkg;

        String pkgName = toLowerCamelCase(entityClass);
        return dynamicPkg.replace("{model}", pkgName);
    }
}
