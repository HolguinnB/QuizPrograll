package com.edu.uptc.gui;

import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelBottomMainWindow extends JPanel{
    private static final long serialVersionUID = 1L;
    private JButton btnAddRoom;
    private JButton btnAddReservation;
    private JButton btnShowRooms;
    private JButton btnShowReservations;
    private JButton btnGraphicReports;
    private MainWindow mainWindow;
    
    public PanelBottomMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new FlowLayout());
        setBorder(new EmptyBorder(0, 0, 20, 0));
        setBackground(Color.WHITE);
        
        this.btnAddRoom = new JButton("Agregar Habitación");
        this.btnAddRoom.setActionCommand(HandlingEventsMainWindow.ADD_ROOM);
        this.btnAddRoom.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.btnAddReservation = new JButton("Agregar Reserva");
        this.btnAddReservation.setActionCommand(HandlingEventsMainWindow.ADD_RESERVATION);
        this.btnAddReservation.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.btnShowRooms = new JButton("Ver Habitaciones");
        this.btnShowRooms.setActionCommand(HandlingEventsMainWindow.SHOW_ROOMS);
        this.btnShowRooms.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.btnShowReservations = new JButton("Ver Reservas");
        this.btnShowReservations.setActionCommand(HandlingEventsMainWindow.SHOW_RESERVATIONS);
        this.btnShowReservations.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.btnGraphicReports = new JButton("Reportes Gráficos");
        this.btnGraphicReports.setActionCommand(HandlingEventsMainWindow.SHOW_GRAPHIC_REPORTS);
        this.btnGraphicReports.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.add(btnAddRoom);
        this.add(btnAddReservation);
        this.add(btnShowRooms);
        this.add(btnShowReservations);
        this.add(btnGraphicReports);
    }

    public JButton getBtnAddRoom() { return btnAddRoom; }
    public JButton getBtnAddReservation() { return btnAddReservation; }
    public JButton getBtnShowRooms() { return btnShowRooms; }
    public JButton getBtnShowReservations() { return btnShowReservations; }
    public JButton getBtnGraphicReports() { return btnGraphicReports; }
}