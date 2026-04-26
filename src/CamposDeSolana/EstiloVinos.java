package CamposDeSolana;

import javax.swing.*;
import java.awt.*;

public class EstiloVinos {
    public static Color VINO = new Color(100, 14, 39);
    public static Color HUESO = new Color(250, 248, 240);
    public static Color DORADO = new Color(184, 134, 11);

    public static JButton botonBordeado(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setForeground(VINO);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));


        btn.putClientProperty("JButton.buttonType", "outline"); 
        btn.putClientProperty("JButton.outlineColor", VINO);   
        btn.putClientProperty("JButton.arc", 20);           
        
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(VINO);
                btn.setForeground(Color.WHITE);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(Color.WHITE);
                btn.setForeground(VINO);
            }
        });
        return btn;
    }
}