package com.edu.uptc.persistence;

import com.edu.uptc.Model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeePersistence {
    private Persistence<String> persistence;
    
    public EmployeePersistence() {
        this.persistence = new Persistence<>("data/employees.txt");
    }
    
    public void save(Employee employee) {
        persistence.save(employee.toString());
    }
    
    public List<Employee> findAll() {
        List<Employee> employees = new ArrayList<>();
        List<String> data = persistence.findAll();
        for (String line : data) {
            Employee employee = Employee.fromString(line);
            if (employee != null) {
                employees.add(employee);
            }
        }
        return employees;
    }
    
    public Employee findByUsername(String username) {
        List<Employee> employees = findAll();
        for (Employee employee : employees) {
            if (employee.getUsername().equals(username)) {
                return employee;
            }
        }
        return null;
    }
    
    public boolean validateCredentials(String username, String password) {
        Employee employee = findByUsername(username);
        return employee != null && employee.getPassword().equals(password);
    }
}