package CamposDeSolana;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {
    
    public VentanaLogin() {
        setTitle("Login - Campos de Solana");
        setSize(750, 450); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);
        
        setLayout(new GridLayout(1, 2));

        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setBackground(EstiloVinos.VINO);
        
        JLabel lblLogo = new JLabel();
        try {
            java.net.URL url = getClass().getResource("/res/logo.png");
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
                lblLogo.setIcon(new ImageIcon(img));
            }
        } catch (Exception e) {}
        
        panelIzquierdo.add(lblLogo);

        JPanel panelDerecho = new JPanel(new GridBagLayout());
        panelDerecho.setBackground(EstiloVinos.HUESO);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.gridx = 0;

        JLabel t = new JLabel("ACCESO PREMIUM", SwingConstants.CENTER);
        t.setFont(new Font("Serif", Font.BOLD, 22));
        t.setForeground(EstiloVinos.VINO);
        g.gridwidth = 2; 
        panelDerecho.add(t, g);

        g.gridwidth = 1; 
        g.gridy = 1; 
        panelDerecho.add(new JLabel("Usuario:"), g);
        
        g.gridx = 1; 
        JTextField u = new JTextField(15); 
        u.putClientProperty("JTextField.placeholderText", "Ej: nicole_picole");
        panelDerecho.add(u, g);

        g.gridx = 0; 
        g.gridy = 2; 
        panelDerecho.add(new JLabel("Clave:"), g);
        
        g.gridx = 1; 
        JPasswordField p = new JPasswordField(15); 
        p.putClientProperty("JTextField.placeholderText", "********");
        p.putClientProperty("JPasswordField.showRevealButton", true); 
        panelDerecho.add(p, g);

        g.gridx = 0; 
        g.gridy = 3; 
        g.gridwidth = 2;
        JButton btn = EstiloVinos.botonBordeado("INGRESAR");
        btn.addActionListener(e -> {
            String usuarioIngresado = u.getText();
            String claveIngresada = new String(p.getPassword());

            UsuarioDAO dao = new UsuarioDAO();
            
            Usuario usuarioReal = dao.login(usuarioIngresado, claveIngresada);

            if (usuarioReal != null) {
                Sesion.logueado = true;
                Sesion.nombreUsuario = usuarioReal.getUsername();
                Sesion.idClienteLogueado = usuarioReal.getIdCliente();
                
                if (!Sesion.vinoSeleccionado.isEmpty()) {
                    new VentanaPedidos().setVisible(true);
                } else {
                    new MenuPrincipal().setVisible(true);
                }
                dispose();
            }else {
                JOptionPane.showMessageDialog(this, 
                    "Usuario o contraseña incorrectos", 
                    "Error de Acceso",
                    JOptionPane.ERROR_MESSAGE);
                

                u.setText("");
                p.setText("");
                u.requestFocus();
            }
        });
        panelDerecho.add(btn, g);

        g.gridy = 4;
        JButton btnReg = new JButton("<html><u>¿No tienes cuenta? Regístrate aquí</u></html>");
        btnReg.setBorderPainted(false); 
        btnReg.setContentAreaFilled(false);
        btnReg.setForeground(Color.GRAY);
        btnReg.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnReg.addActionListener(e -> { 
            new VentanaRegistro().setVisible(true);
            dispose(); 
        });
        panelDerecho.add(btnReg, g);

        g.gridy = 5;
        JButton btnVolver = EstiloVinos.botonBordeado("VOLVER");
        btnVolver.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            dispose();
        });
        panelDerecho.add(btnVolver, g);

        add(panelIzquierdo);
        add(panelDerecho);
    }
}