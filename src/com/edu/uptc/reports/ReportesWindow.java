package com.edu.uptc.reports;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.edu.uptc.gui.MainWindow;

public class ReportesWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private MainWindow mainWindow;
    private JComboBox<String> comboReportType;
    private JButton btnGenerate;
    private JButton btnClose;
    
    public ReportesWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        initializeUI();
        setupComponents();
        setupEvents();
    }
    
    private void initializeUI() {
        setTitle("Reportes Gráficos - Hotel");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
    }
    
    private void setupComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        controlPanel.setBackground(Color.WHITE);
        
        JLabel lblReportType = new JLabel("Seleccione el tipo de reporte:");
        String[] reportTypes = {
            "Estadísticas de Habitaciones (Barras)",
            "Tipos de Habitación (Torta)", 
            "Reservas por Mes (Línea)",
            "Ocupación por Tipo (Área)"
        };
        comboReportType = new JComboBox<>(reportTypes);
        comboReportType.setPreferredSize(new Dimension(250, 30));
        
        controlPanel.add(lblReportType);
        controlPanel.add(comboReportType);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        btnGenerate = new JButton("Generar Reporte");
        btnGenerate.setBackground(new Color(24, 36, 110));
        btnGenerate.setForeground(Color.WHITE);
        
        btnClose = new JButton("Cerrar");
        btnClose.setBackground(Color.GRAY);
        btnClose.setForeground(Color.WHITE);
        
        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnClose);
        
        mainPanel.add(controlPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void setupEvents() {
        btnGenerate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateSelectedReport();
            }
        });
        
        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void generateSelectedReport() {
        String selectedReport = (String) comboReportType.getSelectedItem();
        
        switch(selectedReport) {
            case "Estadísticas de Habitaciones (Barras)":
                new GraficoBarrasHotel(mainWindow).setVisible(true);
                break;
            case "Tipos de Habitación (Torta)":
                new GraficoTortaHotel(mainWindow).setVisible(true);
                break;
            case "Reservas por Mes (Línea)":
                new GraficoLineaHotel(mainWindow).setVisible(true);
                break;
            case "Ocupación por Tipo (Área)":
                new GraficoAreaHotel(mainWindow).setVisible(true);
                break;
        }
    }
}