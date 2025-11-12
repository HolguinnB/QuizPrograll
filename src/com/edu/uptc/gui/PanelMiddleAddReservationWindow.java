package com.edu.uptc.gui;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelMiddleAddReservationWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    private JLabel lblReservationCode;
    private JLabel lblRoomNumber;
    private JLabel lblCustomerName;
    private JLabel lblEntryDate;
    private JLabel lblDepartureDate;
    
    private StyledTextField inputReservationCode;
    private StyledTextField inputRoomNumber;
    private StyledTextField inputCustomerName;
    private StyledTextField inputEntryDate;
    private StyledTextField inputDepartureDate;
    
    public PanelMiddleAddReservationWindow(MainWindow mainWindow) {
        this.setBackground(Color.WHITE);
        this.setBorder(new EmptyBorder(20, 35, 20, 35));
        setLayout(new GridLayout(10, 1));
        
        this.lblReservationCode = new JLabel("Código de Reserva:");
        this.lblRoomNumber = new JLabel("Número de Habitación:");
        this.lblCustomerName = new JLabel("Nombre del Cliente:");
        this.lblEntryDate = new JLabel("Fecha de Entrada (YYYY-MM-DD):");
        this.lblDepartureDate = new JLabel("Fecha de Salida (YYYY-MM-DD):");
        
        this.inputReservationCode = new StyledTextField(false);
        this.inputRoomNumber = new StyledTextField(false);
        this.inputCustomerName = new StyledTextField(false);
        this.inputEntryDate = new StyledTextField(false);
        this.inputDepartureDate = new StyledTextField(false);
        
        this.add(this.lblReservationCode);
        this.add(this.inputReservationCode);
        this.add(this.lblRoomNumber);
        this.add(this.inputRoomNumber);
        this.add(this.lblCustomerName);
        this.add(this.inputCustomerName);
        this.add(this.lblEntryDate);
        this.add(this.inputEntryDate);
        this.add(this.lblDepartureDate);
        this.add(this.inputDepartureDate);
    }

    public StyledTextField getInputReservationCode() { return inputReservationCode; }
    public StyledTextField getInputRoomNumber() { return inputRoomNumber; }
    public StyledTextField getInputCustomerName() { return inputCustomerName; }
    public StyledTextField getInputEntryDate() { return inputEntryDate; }
    public StyledTextField getInputDepartureDate() { return inputDepartureDate; }
}