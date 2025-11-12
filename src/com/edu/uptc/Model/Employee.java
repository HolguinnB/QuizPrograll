package com.edu.uptc.Model;


public class Employee {
    private String username;
    private String password;
    
    public Employee() {}
    
    public Employee(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Getters y Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    @Override
    public String toString() {
        return username + "," + password;
    }
    
    public static Employee fromString(String data) {
        String[] parts = data.split(",");
        if (parts.length == 2) {
            return new Employee(parts[0], parts[1]);
        }
        return null;
    }
}