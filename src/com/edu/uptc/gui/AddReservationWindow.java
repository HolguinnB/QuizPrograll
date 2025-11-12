package com.edu.uptc.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AddReservationWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private JLabel lblTitle;
    private PanelMiddleAddReservationWindow panelMiddleAddReservationWindow;
    private PanelSouthAddWindow panelSouthAddWindow;

    public AddReservationWindow(MainWindow mainWindow) {
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        this.panelMiddleAddReservationWindow = new PanelMiddleAddReservationWindow(mainWindow);
        this.panelSouthAddWindow = new PanelSouthAddWindow(mainWindow, "reservation");
        
        JPanel panelNorth = new JPanel();
        this.lblTitle = new JLabel("Agregar Reserva");
        Font fontAux = lblTitle.getFont();
        Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
        this.lblTitle.setFont(fontTitle);
        panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelNorth.add(this.lblTitle);
        panelNorth.setBackground(Color.WHITE);
        
        this.add(panelNorth, BorderLayout.NORTH);
        this.add(this.panelMiddleAddReservationWindow, BorderLayout.CENTER);
        this.add(panelSouthAddWindow, BorderLayout.SOUTH);
    }

    public PanelMiddleAddReservationWindow getPanelMiddleAddReservationWindow() {
        return panelMiddleAddReservationWindow;
    }
}