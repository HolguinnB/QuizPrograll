package com.edu.uptc.Interfaces;

import java.util.List;

public interface ActionsFile<T> {
	
    void save(T entity);
    List<T> findAll();
    T findById(String id);
    void update(T entity);
    void delete(String id);
}