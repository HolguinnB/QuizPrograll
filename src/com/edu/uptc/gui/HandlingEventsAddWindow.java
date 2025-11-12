package com.edu.uptc.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import com.edu.uptc.Model.*;
import com.edu.uptc.Enums.*;
import com.edu.uptc.Enums.Enums.RoomStatus;
import com.edu.uptc.Enums.Enums.RoomType;

public class HandlingEventsAddWindow implements ActionListener {
    
    private MainWindow mainWindow;
    private boolean isRoom;
    
    public static final String GET_BACK = "GET_BACK";
    public static final String ADD_ROOM = "ADD_ROOM";
    public static final String ADD_RESERVATION = "ADD_RESERVATION";
    
    public HandlingEventsAddWindow(MainWindow mainWindow, boolean isRoom) {
        this.mainWindow = mainWindow;
        this.isRoom = isRoom;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()) {
            case GET_BACK:
                if(isRoom) {
                    clearRoomFields();
                    this.mainWindow.getAddRoomWindow().setVisible(false);
                } else {
                    clearReservationFields();
                    this.mainWindow.getAddReservationWindow().setVisible(false);
                }
                break;
            case ADD_ROOM:
                addRoom();
                break;
            case ADD_RESERVATION:
                addReservation();
                break;
        }
    }
    
    private void clearRoomFields() {
        this.mainWindow.getAddRoomWindow().getPanelMiddleAddRoomWindow().getInputRoomNumber().setText("");
        this.mainWindow.getAddRoomWindow().getPanelMiddleAddRoomWindow().getComboRoomType().setSelectedIndex(0);
        this.mainWindow.getAddRoomWindow().getPanelMiddleAddRoomWindow().getComboRoomStatus().setSelectedIndex(0);
    }
    
    private void clearReservationFields() {
        this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputReservationCode().setText("");
        this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputRoomNumber().setText("");
        this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputCustomerName().setText("");
        this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputEntryDate().setText("");
        this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputDepartureDate().setText("");
    }
    
    private void addRoom() {
        try {
            String roomNumber = this.mainWindow.getAddRoomWindow().getPanelMiddleAddRoomWindow().getInputRoomNumber().getText();
            String roomTypeStr = (String) this.mainWindow.getAddRoomWindow().getPanelMiddleAddRoomWindow().getComboRoomType().getSelectedItem();
            String roomStatusStr = (String) this.mainWindow.getAddRoomWindow().getPanelMiddleAddRoomWindow().getComboRoomStatus().getSelectedItem();
            
            if (roomNumber.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: El número de habitación es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            RoomType roomType = RoomType.valueOf(roomTypeStr);
            RoomStatus roomStatus = RoomStatus.valueOf(roomStatusStr);
            
            HotelRoom room = new HotelRoom(roomNumber, roomType, roomStatus, mainWindow.getLoggedInEmployee());
            
            // Verificar si la habitación ya existe
            if (mainWindow.getHotelRoomPersistence().findByRoomNumber(roomNumber) != null) {
                JOptionPane.showMessageDialog(null, "Error: Ya existe una habitación con ese número", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            mainWindow.getHotelRoomPersistence().save(room);
            this.mainWindow.getAddRoomWindow().setVisible(false);
            JOptionPane.showMessageDialog(null, "Habitación creada exitosamente");
            this.mainWindow.showRooms();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addReservation() {
        try {
            String reservationCode = this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputReservationCode().getText();
            String roomNumber = this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputRoomNumber().getText();
            String customerName = this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputCustomerName().getText();
            String entryDateStr = this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputEntryDate().getText();
            
            if (reservationCode.isEmpty() || roomNumber.isEmpty() || customerName.isEmpty() || entryDateStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Verificar si la habitación existe y está disponible
            HotelRoom room = mainWindow.getHotelRoomPersistence().findByRoomNumber(roomNumber);
            if (room == null) {
                JOptionPane.showMessageDialog(null, "Error: No existe una habitación con ese número", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (room.getStatus() != RoomStatus.AVAILABLE) {
                JOptionPane.showMessageDialog(null, "Error: La habitación no está disponible", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Verificar si ya existe una reserva con ese código
            if (mainWindow.getReservationPersistence().findByReservationCode(reservationCode) != null) {
                JOptionPane.showMessageDialog(null, "Error: Ya existe una reserva con ese código", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            LocalDate entryDate = LocalDate.parse(entryDateStr);
            LocalDate departureDate = null;
            
            String departureDateStr = this.mainWindow.getAddReservationWindow().getPanelMiddleAddReservationWindow().getInputDepartureDate().getText();
            if (!departureDateStr.isEmpty()) {
                departureDate = LocalDate.parse(departureDateStr);
            }
            
            RoomReservation reservation = new RoomReservation(reservationCode, entryDate, departureDate, customerName, roomNumber);
            
            mainWindow.getReservationPersistence().save(reservation);
            
            // Actualizar estado de la habitación a ocupada
            room.setStatus(RoomStatus.BUSY);
            mainWindow.getHotelRoomPersistence().update(room);
            
            this.mainWindow.getAddReservationWindow().setVisible(false);
            JOptionPane.showMessageDialog(null, "Reserva creada exitosamente");
            this.mainWindow.showReservations();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}