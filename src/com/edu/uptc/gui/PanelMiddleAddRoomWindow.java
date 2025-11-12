package com.edu.uptc.gui;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.edu.uptc.Enums.*;

public class PanelMiddleAddRoomWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    private JLabel lblRoomNumber;
    private JLabel lblRoomType;
    private JLabel lblRoomStatus;
    
    private StyledTextField inputRoomNumber;
    private JComboBox<String> comboRoomType;
    private JComboBox<String> comboRoomStatus;
    
    public PanelMiddleAddRoomWindow() {
        this.setBackground(Color.WHITE);
        this.setBorder(new EmptyBorder(20, 35, 20, 35));
        setLayout(new GridLayout(8, 1));
        
        this.lblRoomNumber = new JLabel("Número de Habitación:");
        this.lblRoomType = new JLabel("Tipo de Habitación:");
        this.lblRoomStatus = new JLabel("Estado:");
        
        this.inputRoomNumber = new StyledTextField(false);
        
        String[] roomTypes = {"SIMPLE_ROOM", "DOUBLE_ROOM", "SUITE_ROOM"};
        this.comboRoomType = new JComboBox<>(roomTypes);
        
        String[] roomStatus = {"AVAILABLE", "BUSY"};
        this.comboRoomStatus = new JComboBox<>(roomStatus);
        
        this.add(this.lblRoomNumber);
        this.add(this.inputRoomNumber);
        this.add(this.lblRoomType);
        this.add(this.comboRoomType);
        this.add(this.lblRoomStatus);
        this.add(this.comboRoomStatus);
    }

    public StyledTextField getInputRoomNumber() { return inputRoomNumber; }
    public JComboBox<String> getComboRoomType() { return comboRoomType; }
    public JComboBox<String> getComboRoomStatus() { return comboRoomStatus; }
}