package com.edu.uptc.gui;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelRightMainWindow extends JPanel{
    private static final long serialVersionUID = 1L;
    private JButton btnSeeMore;
    private JButton btnDelete;
    private JButton btnUpdateDeparture;
    private JButton btnCancelReservation;
    private MainWindow mainWindow;
    
    public PanelRightMainWindow(MainWindow mainWindow) {
        setBorder(new EmptyBorder(200, 15, 0, 15));
        setLayout(new GridLayout(10, 1));
        this.mainWindow = mainWindow;
        
        this.btnSeeMore = new JButton("Ver más");
        this.btnDelete = new JButton("Eliminar");
        this.btnUpdateDeparture = new JButton("Actualizar Salida");
        this.btnCancelReservation = new JButton("Cancelar Reserva");
        
        updateButtons(true);
        
        this.add(btnSeeMore);
        this.add(btnDelete);
        this.add(btnUpdateDeparture);
        this.add(btnCancelReservation);
    }
    
    public void updateButtons(boolean isRoom) {
        // Limpiar listeners anteriores
        for (java.awt.event.ActionListener al : btnSeeMore.getActionListeners()) {
            btnSeeMore.removeActionListener(al);
        }
        for (java.awt.event.ActionListener al : btnDelete.getActionListeners()) {
            btnDelete.removeActionListener(al);
        }
        for (java.awt.event.ActionListener al : btnUpdateDeparture.getActionListeners()) {
            btnUpdateDeparture.removeActionListener(al);
        }
        for (java.awt.event.ActionListener al : btnCancelReservation.getActionListeners()) {
            btnCancelReservation.removeActionListener(al);
        }
        
        if (isRoom) {
            btnSeeMore.setActionCommand(HandlingEventsMainWindow.SEE_MORE_ROOM);
            btnDelete.setActionCommand(HandlingEventsMainWindow.DELETE_ROOM);
            btnUpdateDeparture.setVisible(false);
            btnCancelReservation.setVisible(false);
        } else {
            btnSeeMore.setActionCommand(HandlingEventsMainWindow.SEE_MORE_RESERVATION);
            btnDelete.setActionCommand(HandlingEventsMainWindow.DELETE_RESERVATION);
            btnUpdateDeparture.setActionCommand(HandlingEventsMainWindow.UPDATE_DEPARTURE);
            btnCancelReservation.setActionCommand(HandlingEventsMainWindow.CANCEL_RESERVATION);
            btnUpdateDeparture.setVisible(true);
            btnCancelReservation.setVisible(true);
        }
        
        btnSeeMore.addActionListener(mainWindow.getHandlingEventsMainWindow());
        btnDelete.addActionListener(mainWindow.getHandlingEventsMainWindow());
        btnUpdateDeparture.addActionListener(mainWindow.getHandlingEventsMainWindow());
        btnCancelReservation.addActionListener(mainWindow.getHandlingEventsMainWindow());
    }

    public JButton getBtnSeeMore() { return btnSeeMore; }
    public JButton getBtnDelete() { return btnDelete; }
    public JButton getBtnUpdateDeparture() { return btnUpdateDeparture; }
    public JButton getBtnCancelReservation() { return btnCancelReservation; }
}