package com.edu.uptc.persistence;

import com.edu.uptc.Interfaces.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Persistence<T> implements ActionsFile<T> {
    private String fileName;
    
    public Persistence(String fileName) {
        this.fileName = fileName;
    }
    
    @Override
    public void save(T entity) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(entity.toString());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public List<T> findAll() {
        List<T> entities = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // La conversión específica se hará en las clases hijas
                entities.add((T) line);
            }
        } catch (IOException e) {
            // Archivo no existe, se creará cuando se guarde el primer dato
        }
        return entities;
    }
    
    @Override
    public T findById(String id) {
        List<T> entities = findAll();
        for (T entity : entities) {
            if (entity.toString().startsWith(id + ",")) {
                return entity;
            }
        }
        return null;
    }
    
    @Override
    public void update(T entity) {
        List<T> entities = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (T current : entities) {
                if (current.toString().startsWith(getId(entity) + ",")) {
                    writer.write(entity.toString());
                } else {
                    writer.write(current.toString());
                }
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void delete(String id) {
        List<T> entities = findAll();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (T entity : entities) {
                if (!entity.toString().startsWith(id + ",")) {
                    writer.write(entity.toString());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private String getId(T entity) {
        return entity.toString().split(",")[0];
    }
}