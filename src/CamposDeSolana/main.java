package CamposDeSolana;

import java.awt.EventQueue;
import java.sql.Connection;
import javax.swing.UIManager;

public class main { 

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatIntelliJLaf());
            UIManager.put("Button.arc", 15);
            UIManager.put("Component.arc", 15);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        EventQueue.invokeLater(() -> {
            new MenuPrincipal().setVisible(true);
        });
    }
}

