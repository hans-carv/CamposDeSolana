package CamposDeSolana;

import javax.swing.*;
import java.awt.*;

public class VentanaRegistro extends JFrame {
    
    public VentanaRegistro() {
        setTitle("Crear Cuenta Nueva - Campos de Solana");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new GridLayout(1, 2));

        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setBackground(EstiloVinos.VINO);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;

        JLabel t = new JLabel("REGISTRO DE CLIENTE", SwingConstants.CENTER);
        t.setFont(new Font("Serif", Font.BOLD, 22));
        t.setForeground(Color.WHITE);
        g.gridwidth = 2; 
        panelIzquierdo.add(t, g);

        g.gridwidth = 1; 
        g.gridy = 1; 
        JLabel lblNom = new JLabel("Nombre Completo:");
        lblNom.setForeground(Color.WHITE);
        panelIzquierdo.add(lblNom, g);
        
        g.gridx = 1; 
        JTextField txtNom = new JTextField(15); 
        txtNom.putClientProperty("JTextField.placeholderText", "Ej: Nicole Hernandez");
        panelIzquierdo.add(txtNom, g);

        g.gridx = 0; 
        g.gridy = 2; 
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setForeground(Color.WHITE);
        panelIzquierdo.add(lblUser, g);
        
        g.gridx = 1; 
        JTextField txtUser = new JTextField(15); 
        txtUser.putClientProperty("JTextField.placeholderText", "Ej: nicole_picole");
        panelIzquierdo.add(txtUser, g);

        g.gridx = 0; 
        g.gridy = 3; 
        JLabel lblPass = new JLabel("Password:");
        lblPass.setForeground(Color.WHITE);
        panelIzquierdo.add(lblPass, g);
        
        g.gridx = 1; 
        JPasswordField txtPass = new JPasswordField(15); 
        txtPass.putClientProperty("JTextField.placeholderText", "Mínimo 6 caracteres");
        txtPass.putClientProperty("JPasswordField.showRevealButton", true);
        panelIzquierdo.add(txtPass, g);

        g.gridx = 0; 
        g.gridy = 4; 
        g.gridwidth = 2;
        JButton btnReg = EstiloVinos.botonBordeado("CREAR CUENTA");
        btnReg.addActionListener(e -> {
            String nombreStr = txtNom.getText().trim();
            String userStr = txtUser.getText().trim();
            String passStr = new String(txtPass.getPassword()).trim();

            if (nombreStr.isEmpty() || userStr.isEmpty() || passStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, llene todos los campos.", 
                                              "Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!nombreStr.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
                JOptionPane.showMessageDialog(this, "El nombre completo solo puede contener letras y espacios (sin números ni símbolos).", 
                                              "Formato Inválido", JOptionPane.WARNING_MESSAGE);
                txtNom.requestFocus();
                return;
            }

            if (!userStr.matches(".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*")) {
                JOptionPane.showMessageDialog(this, "El nombre de usuario debe contener al menos una letra.", 
                                              "Formato Inválido", JOptionPane.WARNING_MESSAGE);
                txtUser.requestFocus();
                return;
            }

            if (passStr.length() < 6) {
                JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 6 caracteres válidos.", 
                                              "Seguridad insuficiente", JOptionPane.WARNING_MESSAGE);
                txtPass.setText("");
                txtPass.requestFocus();
                return;
            }

            if (passStr.contains(" ")) {
                JOptionPane.showMessageDialog(this, "La contraseña no puede contener espacios en blanco.", 
                                              "Seguridad insuficiente", JOptionPane.WARNING_MESSAGE);
                txtPass.setText("");
                txtPass.requestFocus();
                return;
            }

            UsuarioDAO usrDao = new UsuarioDAO();

            if (usrDao.existeUsername(userStr)) {
                JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya está en uso. Por favor, elija otro.", 
                                              "Usuario no disponible", JOptionPane.ERROR_MESSAGE);
                txtUser.setText("");
                txtPass.setText("");
                txtUser.requestFocus();
                return;
            }

            ClienteDAO cliDao = new ClienteDAO();
            Cliente nuevoCliente = new Cliente(nombreStr);
            int idClienteGenerado = cliDao.insertarCliente(nuevoCliente);

            if (idClienteGenerado > 0) {
                Usuario nuevoUsuario = new Usuario(idClienteGenerado, userStr, passStr);
                int idUsuarioGenerado = usrDao.insertarUsuario(nuevoUsuario);

                if (idUsuarioGenerado > 0) {
                    JOptionPane.showMessageDialog(this, "¡Cuenta registrada con éxito! Ya puedes iniciar sesión.", 
                                                  "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
                    new VentanaLogin().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Ocurrió un error al guardar las credenciales del usuario.", 
                                                  "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
                    txtNom.setText("");
                    txtUser.setText("");
                    txtPass.setText("");
                    txtNom.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Ocurrió un error al registrar los datos del cliente.", 
                                              "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
                txtNom.setText("");
                txtUser.setText("");
                txtPass.setText("");
                txtNom.requestFocus();
            }
        });
        
        JPanel panelBtn = new JPanel();
        panelBtn.setOpaque(false);
        panelBtn.add(btnReg);
        panelIzquierdo.add(panelBtn, g);

        g.gridy = 5;
        JButton btnVolver = new JButton("<html><u>Volver al Login</u></html>");
        btnVolver.setBorderPainted(false); 
        btnVolver.setContentAreaFilled(false);
        btnVolver.setForeground(new Color(200, 200, 200));
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener(e -> { 
            new VentanaLogin().setVisible(true); 
            dispose(); 
        });
        panelIzquierdo.add(btnVolver, g);

        JPanel panelDerecho = new JPanel(new GridBagLayout());
        panelDerecho.setBackground(EstiloVinos.HUESO);
        
        JLabel lblLogo = new JLabel();
        try {
            java.net.URL url = getClass().getResource("/res/logo.png");
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
                lblLogo.setIcon(new ImageIcon(img));
            }
        } catch (Exception e) {}
        
        panelDerecho.add(lblLogo);

        add(panelIzquierdo);
        add(panelDerecho);
    }
}