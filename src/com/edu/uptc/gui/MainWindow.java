package com.edu.uptc.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import com.edu.uptc.persistence.HotelRoomPersistence;
import com.edu.uptc.persistence.RoomReservationPersistence;
import com.edu.uptc.persistence.EmployeePersistence;

public class MainWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private OptionsBar optionBar;
    private PanelNorthMainWindow panelNorthMainWindow;
    private PanelMiddleMainWindow panelMiddleMainWindow;
    private PanelBottomMainWindow panelBottomMainWindow;
    private PanelRightMainWindow panelRightMainWindow;
    
    private AddRoomWindow addRoomWindow;
    private AddReservationWindow addReservationWindow;
    
    private HandlingEventsMainWindow handlingEventsMainWindow;
    private HotelRoomPersistence hotelRoomPersistence;
    private RoomReservationPersistence reservationPersistence;
    private EmployeePersistence employeePersistence;
    
    private boolean showingRooms = true;
    private String loggedInEmployee;
    
    public MainWindow(String loggedInEmployee) {
        this.loggedInEmployee = loggedInEmployee;
        
        setSize(1024, 690);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.WHITE);
        setTitle("Sistema de Gestión Hotelera - Usuario: " + loggedInEmployee);
        
        this.handlingEventsMainWindow = new HandlingEventsMainWindow(this);
        this.hotelRoomPersistence = new HotelRoomPersistence();
        this.reservationPersistence = new RoomReservationPersistence();
        this.employeePersistence = new EmployeePersistence();
        
        this.optionBar = new OptionsBar(this);
        this.panelNorthMainWindow = new PanelNorthMainWindow(this);
        this.panelMiddleMainWindow = new PanelMiddleMainWindow(this);
        this.panelBottomMainWindow = new PanelBottomMainWindow(this);
        this.panelRightMainWindow = new PanelRightMainWindow(this);
        this.panelRightMainWindow.setVisible(false);
        
        this.addRoomWindow = new AddRoomWindow(this);
        this.addReservationWindow = new AddReservationWindow(this);
        
        this.setJMenuBar(optionBar);
        this.add(panelNorthMainWindow, BorderLayout.NORTH);
        this.add(this.panelMiddleMainWindow, BorderLayout.CENTER);
        this.add(panelBottomMainWindow, BorderLayout.SOUTH);
        this.add(panelRightMainWindow, BorderLayout.EAST);
        
        this.showRooms();
    }
    
    public void showRooms() {
        this.showingRooms = true;
        this.panelNorthMainWindow.getLblTitleMainWindow().setText("ADMINISTRACIÓN DE HABITACIONES");
        this.panelMiddleMainWindow.setDefaultTableModel(new String[]{"Número", "Tipo", "Estado", "Empleado"});
        this.panelRightMainWindow.updateButtons(true);
        loadRoomsTable();
        this.panelRightMainWindow.setVisible(false);
    }
    
    public void showReservations() {
        this.showingRooms = false;
        this.panelNorthMainWindow.getLblTitleMainWindow().setText("ADMINISTRACIÓN DE RESERVAS");
        this.panelMiddleMainWindow.setDefaultTableModel(new String[]{"Código", "Habitación", "Cliente", "Entrada", "Salida", "Estado"});
        this.panelRightMainWindow.updateButtons(false);
        loadReservationsTable();
        this.panelRightMainWindow.setVisible(false);
    }
    
    private void loadRoomsTable() {
        this.clearTable();
        this.hotelRoomPersistence.findAll().forEach(room -> {
            Object[] row = new Object[] {
                room.getRoomNumber(), 
                room.getTypeOfRoom(), 
                room.getStatus(), 
                room.getEmployeeName()
            };
            this.panelMiddleMainWindow.addRow(row);
        });
    }
    
    private void loadReservationsTable() {
        this.clearTable();
        this.reservationPersistence.findAll().forEach(reservation -> {
            Object[] row = new Object[] {
                reservation.getReservationCode(), 
                reservation.getRoomNumber(), 
                reservation.getCustomerName(), 
                reservation.getEntryDate(),
                reservation.getDepartureDate(),
                reservation.isActive() ? "Activa" : "Cancelada"
            };
            this.panelMiddleMainWindow.addRow(row);
        });
    }
    
    private void clearTable(){
        for(int i = (this.panelMiddleMainWindow.getDtm().getRowCount() - 1) ; i >= 0 ; i--){    
            this.panelMiddleMainWindow.getDtm().removeRow(i);
        }    
    }
    
    public boolean isShowingRooms() { return showingRooms; }
    public HotelRoomPersistence getHotelRoomPersistence() { return hotelRoomPersistence; }
    public RoomReservationPersistence getReservationPersistence() { return reservationPersistence; }
    public EmployeePersistence getEmployeePersistence() { return employeePersistence; }
    public OptionsBar getOptionBar() { return optionBar; }
    public PanelNorthMainWindow getPanelNorthMainWindow() { return panelNorthMainWindow; }
    public PanelMiddleMainWindow getPanelMiddleMainWindow() { return panelMiddleMainWindow; }
    public PanelBottomMainWindow getPanelBottomMainWindow() { return panelBottomMainWindow; }
    public PanelRightMainWindow getPanelRightMainWindow() { return panelRightMainWindow; }
    public AddRoomWindow getAddRoomWindow() { return addRoomWindow; }
    public AddReservationWindow getAddReservationWindow() { return addReservationWindow; }
    public HandlingEventsMainWindow getHandlingEventsMainWindow() { return handlingEventsMainWindow; }
    public String getLoggedInEmployee() { return loggedInEmployee; }
}