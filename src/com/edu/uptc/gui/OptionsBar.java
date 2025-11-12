package com.edu.uptc.gui;

import java.awt.Color;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class OptionsBar extends JMenuBar{
    private static final long serialVersionUID = 1L;
    
    private JMenu optMenuRooms;
    private JMenu optMenuReservations;
    private JMenu optMenuReports;
    
    private JMenuItem optCreateRoom;
    private JMenuItem optCreateReservation;
    private JMenuItem optShowRooms;
    private JMenuItem optShowReservations;
    private JMenuItem optGraphicReports;
    private JMenuItem optExit;
    
    private MainWindow mainWindow;
    
    public OptionsBar(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.setBackground(Color.WHITE);
        
        this.optMenuRooms = new JMenu("Habitaciones");
        this.optMenuReservations = new JMenu("Reservas");
        this.optMenuReports = new JMenu("Reportes");
        
        // Opciones de Habitaciones
        this.optCreateRoom = new JMenuItem("Agregar Habitación");
        this.optCreateRoom.setActionCommand(HandlingEventsMainWindow.ADD_ROOM);
        this.optCreateRoom.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        this.optShowRooms = new JMenuItem("Ver Habitaciones");
        this.optShowRooms.setActionCommand(HandlingEventsMainWindow.SHOW_ROOMS);
        this.optShowRooms.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        // Opciones de Reservas
        this.optCreateReservation = new JMenuItem("Agregar Reserva");
        this.optCreateReservation.setActionCommand(HandlingEventsMainWindow.ADD_RESERVATION);
        this.optCreateReservation.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        this.optShowReservations = new JMenuItem("Ver Reservas");
        this.optShowReservations.setActionCommand(HandlingEventsMainWindow.SHOW_RESERVATIONS);
        this.optShowReservations.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        // Opciones de Reportes
        this.optGraphicReports = new JMenuItem("Reportes con Gráficas");
        this.optGraphicReports.setActionCommand(HandlingEventsMainWindow.SHOW_GRAPHIC_REPORTS);
        this.optGraphicReports.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        this.optExit = new JMenuItem("Salir");
        this.optExit.setActionCommand(HandlingEventsMainWindow.EXIT);
        this.optExit.addActionListener(this.mainWindow.getHandlingEventsMainWindow());
        
        // Construir menú de Habitaciones
        this.optMenuRooms.add(this.optCreateRoom);
        this.optMenuRooms.add(this.optShowRooms);
        
        // Construir menú de Reservas
        this.optMenuReservations.add(this.optCreateReservation);
        this.optMenuReservations.add(this.optShowReservations);
        
        // Construir menú de Reportes
        this.optMenuReports.add(this.optGraphicReports);
        this.optMenuReports.addSeparator();
        this.optMenuReports.add(this.optExit);
        
        // Agregar todos los menús a la barra
        this.add(optMenuRooms);
        this.add(optMenuReservations);
        this.add(optMenuReports);
    }
}