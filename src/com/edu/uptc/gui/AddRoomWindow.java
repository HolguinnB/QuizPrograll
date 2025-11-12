package com.edu.uptc.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class AddRoomWindow extends JFrame {
    private static final long serialVersionUID = 1L;
    private JLabel lblTitle;
    private PanelMiddleAddRoomWindow panelMiddleAddRoomWindow;
    private PanelSouthAddWindow panelSouthAddWindow;

    public AddRoomWindow(MainWindow mainWindow) {
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        this.panelMiddleAddRoomWindow = new PanelMiddleAddRoomWindow();
        this.panelSouthAddWindow = new PanelSouthAddWindow(mainWindow, "room");
        
        JPanel panelNorth = new JPanel();
        this.lblTitle = new JLabel("Agregar Habitación");
        Font fontAux = lblTitle.getFont();
        Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
        this.lblTitle.setFont(fontTitle);
        panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelNorth.add(this.lblTitle);
        panelNorth.setBackground(Color.WHITE);
        
        this.add(panelNorth, BorderLayout.NORTH);
        this.add(this.panelMiddleAddRoomWindow, BorderLayout.CENTER);
        this.add(panelSouthAddWindow, BorderLayout.SOUTH);
    }

    public PanelMiddleAddRoomWindow getPanelMiddleAddRoomWindow() {
        return panelMiddleAddRoomWindow;
    }
}