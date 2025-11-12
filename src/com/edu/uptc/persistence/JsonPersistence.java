package com.edu.uptc.persistence;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.edu.uptc.Interfaces.ActionsFile;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JsonPersistence<T> implements ActionsFile<T> {
    private String fileName;
    private Gson gson;
    private Type listType;

    public JsonPersistence(String fileName, Class<T> clazz) {
        this.fileName = fileName;
        this.gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .setPrettyPrinting()
                .create();
        this.listType = TypeToken.getParameterized(List.class, clazz).getType();
        createFileIfNotExists();
    }

    private void createFileIfNotExists() {
        File file = new File(fileName);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
                // Escribir una lista vacía al archivo
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("[]");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void save(T entity) {
        List<T> entities = findAll();
        entities.add(entity);
        saveAll(entities);
    }

    @Override
    public List<T> findAll() {
        try (Reader reader = new FileReader(fileName)) {
            List<T> entities = gson.fromJson(reader, listType);
            return entities != null ? entities : new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Error leyendo archivo JSON: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public T findById(String id) {
        List<T> entities = findAll();
        for (T entity : entities) {
            if (getEntityId(entity).equals(id)) {
                return entity;
            }
        }
        return null;
    }

    @Override
    public void update(T entity) {
        List<T> entities = findAll();
        String entityId = getEntityId(entity);
        
        for (int i = 0; i < entities.size(); i++) {
            if (getEntityId(entities.get(i)).equals(entityId)) {
                entities.set(i, entity);
                break;
            }
        }
        saveAll(entities);
    }

    @Override
    public void delete(String id) {
        List<T> entities = findAll();
        entities.removeIf(entity -> getEntityId(entity).equals(id));
        saveAll(entities);
    }

    private void saveAll(List<T> entities) {
        try (FileWriter writer = new FileWriter(fileName)) {
            gson.toJson(entities, writer);
        } catch (IOException e) {
            System.out.println("Error guardando en archivo JSON: " + e.getMessage());
        }
    }

    private String getEntityId(T entity) {
        // Método auxiliar para obtener el ID basado en el tipo de entidad
        if (entity instanceof com.edu.uptc.Model.HotelRoom) {
            return ((com.edu.uptc.Model.HotelRoom) entity).getRoomNumber();
        } else if (entity instanceof com.edu.uptc.Model.RoomReservation) {
            return ((com.edu.uptc.Model.RoomReservation) entity).getReservationCode();
        } else if (entity instanceof com.edu.uptc.Model.Employee) {
            return ((com.edu.uptc.Model.Employee) entity).getUsername();
        }
        return entity.toString();
    }
}