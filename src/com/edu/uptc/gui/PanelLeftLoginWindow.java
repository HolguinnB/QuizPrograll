package com.edu.uptc.gui;

import java.awt.Dimension;
import javax.swing.JPanel;

public class PanelLeftLoginWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    
    public PanelLeftLoginWindow() {
        setPreferredSize(new Dimension(300, getHeight()));
        setBackground(GUIUtils.getPrincipalColor());
    }
}