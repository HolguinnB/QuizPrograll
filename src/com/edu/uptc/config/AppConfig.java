package com.edu.uptc.config;

public class AppConfig {
    private static ParamLoader paramLoader;
    
    static {
        paramLoader = new ParamLoader();
    }
    
    public static String getAppName() {
        return paramLoader.getProperty("app.name");
    }
    
    public static String getVersion() {
        return paramLoader.getProperty("app.version");
    }
}