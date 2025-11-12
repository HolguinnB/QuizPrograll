package com.edu.uptc.gui;

import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import com.edu.uptc.persistence.EmployeePersistence;

public class HandlingEventsLoginWindow implements ActionListener {
    
    public static final String VALIDATE_LOGIN = "VALIDATE_LOGIN";
    private PanelRightLoginWindow panelRightLoginWindow;
    private EmployeePersistence employeePersistence;
    
    public HandlingEventsLoginWindow(PanelRightLoginWindow panelRightLoginWindow) {
        this.panelRightLoginWindow = panelRightLoginWindow;
        this.employeePersistence = new EmployeePersistence();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()) {
            case VALIDATE_LOGIN:
                String username = this.panelRightLoginWindow.getInputUserName().getText();
                String password = new String(this.panelRightLoginWindow.getInputPassword().getPassword());
                
                if(employeePersistence.validateCredentials(username, password)) {
                    Window ventana = SwingUtilities.getWindowAncestor(this.panelRightLoginWindow);
                    if (ventana != null) {
                        ventana.setVisible(false);
                        
                        // Crear y mostrar la ventana principal
                        MainWindow mainWindow = new MainWindow(username);
                        mainWindow.setVisible(true);
                        this.panelRightLoginWindow.getLblMessageError().setVisible(false);
                    }
                } else {
                    this.panelRightLoginWindow.getLblMessageError().setVisible(true);
                }
                break;
        }
    }
}