package com.edu.uptc.gui;

import com.edu.uptc.gui.LoginWindow;

public class GUIStarter {
    public static void main(String[] args) {
        // Establecer el look and feel del sistema
        try {
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Crear y mostrar la ventana de login
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginWindow().setVisible(true);
            }
        });
    }
}