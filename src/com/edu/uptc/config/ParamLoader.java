package com.edu.uptc.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ParamLoader {
	
    private Properties properties;
    
    public ParamLoader() {
        properties = new Properties();
        try {
            properties.load(new FileInputStream("resources/config/appconfig.properties"));
        } catch (IOException e) {
            System.out.println("No se pudo cargar el archivo de configuración");
        }
    }
    
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}