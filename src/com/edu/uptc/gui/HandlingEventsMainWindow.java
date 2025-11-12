package com.edu.uptc.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import com.edu.uptc.Model.HotelRoom;
import com.edu.uptc.Model.RoomReservation;
import com.edu.uptc.Enums.Enums.RoomStatus;
import com.edu.uptc.Enums.Enums.RoomType;;

public class HandlingEventsMainWindow implements ActionListener {
    
    public static final String ADD_ROOM = "ADD_ROOM";
    public static final String ADD_RESERVATION = "ADD_RESERVATION";
    public static final String SEE_MORE_ROOM = "SEE_MORE_ROOM";
    public static final String SEE_MORE_RESERVATION = "SEE_MORE_RESERVATION";
    public static final String DELETE_ROOM = "DELETE_ROOM";
    public static final String DELETE_RESERVATION = "DELETE_RESERVATION";
    public static final String UPDATE_DEPARTURE = "UPDATE_DEPARTURE";
    public static final String CANCEL_RESERVATION = "CANCEL_RESERVATION";
    public static final String SHOW_ROOMS = "SHOW_ROOMS";
    public static final String SHOW_RESERVATIONS = "SHOW_RESERVATIONS";
    public static final String SHOW_GRAPHIC_REPORTS = "SHOW_GRAPHIC_REPORTS";
    public static final String EXIT = "EXIT";
    
    private MainWindow mainWindow;
    
    public HandlingEventsMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()) {
            case ADD_ROOM:
                this.mainWindow.getAddRoomWindow().setVisible(true);
                break;
            case ADD_RESERVATION:
                this.mainWindow.getAddReservationWindow().setVisible(true);
                break;
            case SEE_MORE_ROOM:
                showRoomDetails();
                break;
            case SEE_MORE_RESERVATION:
                showReservationDetails();
                break;
            case DELETE_ROOM:
                deleteRoom();
                break;
            case DELETE_RESERVATION:
                deleteReservation();
                break;
            case UPDATE_DEPARTURE:
                updateDepartureDate();
                break;
            case CANCEL_RESERVATION:
                cancelReservation();
                break;
            case SHOW_ROOMS:
                this.mainWindow.showRooms();
                break;
            case SHOW_RESERVATIONS:
                this.mainWindow.showReservations();
                break;
            case SHOW_GRAPHIC_REPORTS:
                showGraphicReports();
                break;
            case EXIT:
                System.exit(0);
                break;
        }
    }
    
    private void showGraphicReports() {
        try {
            com.edu.uptc.reports.ReportesWindow reportesWindow = 
                new com.edu.uptc.reports.ReportesWindow(mainWindow);
            reportesWindow.setVisible(true);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, 
                "Error al cargar los reportes gráficos: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private void showRoomDetails() {
        int selectedRow = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
        if (selectedRow != -1) {
            String roomNumber = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0).toString();
            HotelRoom room = mainWindow.getHotelRoomPersistence().findByRoomNumber(roomNumber);
            
            if (room != null) {
                StringBuilder content = new StringBuilder();
                content.append("=== INFORMACIÓN DE HABITACIÓN ===\n\n");
                content.append("Número: " + room.getRoomNumber() + "\n");
                content.append("Tipo: " + room.getTypeOfRoom() + "\n");
                content.append("Estado: " + room.getStatus() + "\n");
                content.append("Empleado: " + room.getEmployeeName() + "\n");
                
                java.util.List<RoomReservation> roomReservations = mainWindow.getReservationPersistence().findAll().stream()
                        .filter(r -> r.getRoomNumber().equals(roomNumber))
                        .toList();
                
                if (!roomReservations.isEmpty()) {
                    content.append("\n--- RESERVAS RELACIONADAS ---\n");
                    for (RoomReservation reservation : roomReservations) {
                        content.append("• Código: " + reservation.getReservationCode() + 
                                     " - Cliente: " + reservation.getCustomerName() + 
                                     " - Estado: " + (reservation.isActive() ? "Activa" : "Cancelada") + "\n");
                    }
                }
                
                JOptionPane.showMessageDialog(null, content.toString(), "Detalles de Habitación", 
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void showReservationDetails() {
        int selectedRow = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
        if (selectedRow != -1) {
            String reservationCode = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0).toString();
            RoomReservation reservation = mainWindow.getReservationPersistence().findByReservationCode(reservationCode);
            
            if (reservation != null) {
                StringBuilder content = new StringBuilder();
                content.append("=== INFORMACIÓN DE RESERVA ===\n\n");
                content.append("Código: " + reservation.getReservationCode() + "\n");
                content.append("Habitación: " + reservation.getRoomNumber() + "\n");
                content.append("Cliente: " + reservation.getCustomerName() + "\n");
                content.append("Fecha Entrada: " + reservation.getEntryDate() + "\n");
                content.append("Fecha Salida: " + 
                    (reservation.getDepartureDate() != null ? reservation.getDepartureDate() : "No definida") + "\n");
                content.append("Estado: " + (reservation.isActive() ? "Activa" : "Cancelada") + "\n");
                
                HotelRoom room = mainWindow.getHotelRoomPersistence().findByRoomNumber(reservation.getRoomNumber());
                if (room != null) {
                    content.append("\n--- INFORMACIÓN DE HABITACIÓN ---\n");
                    content.append("Tipo: " + room.getTypeOfRoom() + "\n");
                    content.append("Estado: " + room.getStatus() + "\n");
                }
                
                JOptionPane.showMessageDialog(null, content.toString(), "Detalles de Reserva", 
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void deleteRoom() {
        int selectedRow = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
        if (selectedRow != -1) {
            String roomNumber = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0).toString();
            
            int option = JOptionPane.showConfirmDialog(null, 
                    "¿Estás seguro de que deseas eliminar la habitación " + roomNumber + "?",
                    "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            
            if (option == JOptionPane.YES_OPTION) {
                mainWindow.getHotelRoomPersistence().delete(roomNumber);
                mainWindow.showRooms();
                JOptionPane.showMessageDialog(null, "Habitación eliminada exitosamente");
            }
        }
    }
    
    private void deleteReservation() {
        int selectedRow = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
        if (selectedRow != -1) {
            String reservationCode = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0).toString();
            
            int option = JOptionPane.showConfirmDialog(null, 
                    "¿Estás seguro de que deseas eliminar la reserva " + reservationCode + "?",
                    "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            
            if (option == JOptionPane.YES_OPTION) {
                mainWindow.getReservationPersistence().delete(reservationCode);
                mainWindow.showReservations();
                JOptionPane.showMessageDialog(null, "Reserva eliminada exitosamente");
            }
        }
    }
    
    private void updateDepartureDate() {
        int selectedRow = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
        if (selectedRow != -1) {
            String reservationCode = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0).toString();
            RoomReservation reservation = mainWindow.getReservationPersistence().findByReservationCode(reservationCode);
            
            if (reservation != null && reservation.isActive()) {
                String newDepartureDate = JOptionPane.showInputDialog("Ingrese la nueva fecha de salida (YYYY-MM-DD):");
                if (newDepartureDate != null && !newDepartureDate.trim().isEmpty()) {
                    try {
                        LocalDate departureDate = LocalDate.parse(newDepartureDate);
                        reservation.setDepartureDate(departureDate);
                        mainWindow.getReservationPersistence().update(reservation);
                        mainWindow.showReservations();
                        JOptionPane.showMessageDialog(null, "Fecha de salida actualizada exitosamente");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error: Formato de fecha inválido", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "No se puede actualizar una reserva cancelada", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void cancelReservation() {
        int selectedRow = mainWindow.getPanelMiddleMainWindow().getTable().getSelectedRow();
        if (selectedRow != -1) {
            String reservationCode = mainWindow.getPanelMiddleMainWindow().getTable().getValueAt(selectedRow, 0).toString();
            
            int option = JOptionPane.showConfirmDialog(null, 
                    "¿Estás seguro de que deseas cancelar la reserva " + reservationCode + "?",
                    "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            
            if (option == JOptionPane.YES_OPTION) {
                mainWindow.getReservationPersistence().logicalDelete(reservationCode);
                
                RoomReservation reservation = mainWindow.getReservationPersistence().findByReservationCode(reservationCode);
                if (reservation != null) {
                    HotelRoom room = mainWindow.getHotelRoomPersistence().findByRoomNumber(reservation.getRoomNumber());
                    if (room != null) {
                        room.setStatus(RoomStatus.AVAILABLE);
                        mainWindow.getHotelRoomPersistence().update(room);
                    }
                }
                
                mainWindow.showReservations();
                JOptionPane.showMessageDialog(null, "Reserva cancelada exitosamente");
            }
        }
    }
}