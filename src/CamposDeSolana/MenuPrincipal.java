package CamposDeSolana;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MenuPrincipal extends JFrame {

    private JPanel panelFicha;
    private int imagenActual = 0;
    

    private List<Producto> listaProductosCarrusel; 

    public MenuPrincipal() {
        setTitle("Campos de Solana - Sistema Boutique");
        setSize(850, 850);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(EstiloVinos.HUESO);
        setLayout(new BorderLayout());


        ProductoDAO pDao = new ProductoDAO();
        listaProductosCarrusel = pDao.listarProductos();

        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        header.setBackground(EstiloVinos.VINO);
        header.setPreferredSize(new Dimension(850, 120));
        
        JLabel lblBanner = new JLabel();
        try {
            java.net.URL imgUrl = getClass().getResource("/res/letrado.png");
            if (imgUrl != null) {
                ImageIcon icon = new ImageIcon(imgUrl);
                Image img = icon.getImage().getScaledInstance(400, 90, Image.SCALE_SMOOTH);
                lblBanner.setIcon(new ImageIcon(img));
            } else {
                lblBanner.setText("CAMPOS DE SOLANA");
                lblBanner.setForeground(Color.WHITE);
                lblBanner.setFont(new Font("Serif", Font.ITALIC, 40));
            }
        } catch (Exception e) {}
        header.add(lblBanner);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JLabel lblLogoCircular = new JLabel();
        lblLogoCircular.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            java.net.URL logoUrl = getClass().getResource("/res/logo.png");
            if (logoUrl != null) {
                ImageIcon icon = new ImageIcon(logoUrl);
                Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                lblLogoCircular.setIcon(new ImageIcon(img));
            }
        } catch (Exception e) {}
        gbc.gridy = 0;
        centro.add(lblLogoCircular, gbc);

        String saludo = Sesion.logueado ? "Bienvenido, " + Sesion.nombreUsuario : "Bodega de Vinos de Altura";
        JLabel lblBienvenido = new JLabel(saludo, SwingConstants.CENTER);
        lblBienvenido.setFont(new Font("Serif", Font.PLAIN, 28));
        lblBienvenido.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));
        gbc.gridy = 1;
        centro.add(lblBienvenido, gbc);

        panelFicha = new JPanel(new BorderLayout(20, 0));
        panelFicha.setPreferredSize(new Dimension(550, 280));
        panelFicha.setBackground(EstiloVinos.VINO);
        panelFicha.putClientProperty("FlatLaf.style", "arc: 40"); 
        panelFicha.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 25, 0);
        gbc.fill = GridBagConstraints.NONE;
        centro.add(panelFicha, gbc);
        
        actualizarFicha();


        Timer timer = new Timer(4000, e -> {
            if (listaProductosCarrusel != null && !listaProductosCarrusel.isEmpty()) {
                imagenActual = (imagenActual + 1) % listaProductosCarrusel.size();
                actualizarFicha();
            }
        });
        timer.start();

        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridy = 3;
        JButton btnCat = EstiloVinos.botonBordeado("EXPLORAR CATÁLOGO");
        btnCat.addActionListener(e -> { new VentanaCatalogo().setVisible(true); dispose(); });
        centro.add(btnCat, gbc);

        if (!Sesion.logueado) {
            gbc.gridy = 4;
            JButton btnLog = EstiloVinos.botonBordeado("INICIAR SESIÓN / REGISTRO");
            btnLog.addActionListener(e -> { new VentanaLogin().setVisible(true); dispose(); });
            centro.add(btnLog, gbc);
        } else {
            gbc.gridy = 4;
            JButton btnHist = EstiloVinos.botonBordeado("MI HISTORIAL DE COMPRAS");
            btnHist.addActionListener(e -> { new VentanaHistorial().setVisible(true); dispose(); });
            centro.add(btnHist, gbc);
            
            gbc.gridy = 5;
            JButton btnOut = EstiloVinos.botonBordeado("CERRAR SESIÓN");
            btnOut.addActionListener(e -> { 
                Sesion.logueado = false; 
                Sesion.vinoSeleccionado = ""; 
                new MenuPrincipal().setVisible(true); 
                dispose(); 
            });
            centro.add(btnOut, gbc);
        }

        add(header, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
    }

    private void actualizarFicha() {

        if (listaProductosCarrusel == null || listaProductosCarrusel.isEmpty()) {
            panelFicha.removeAll();
            JLabel lblVacio = new JLabel("Catálogo en actualización...", SwingConstants.CENTER);
            lblVacio.setForeground(Color.WHITE);
            panelFicha.add(lblVacio, BorderLayout.CENTER);
            panelFicha.revalidate();
            panelFicha.repaint();
            return;
        }

        panelFicha.removeAll();
        

        Producto p = listaProductosCarrusel.get(imagenActual);

        JLabel lblImg = new JLabel();
        try {
            java.net.URL url = getClass().getResource(p.getRutaImagen());
            if (url != null) {
                Image img = new ImageIcon(url).getImage().getScaledInstance(200, 250, Image.SCALE_SMOOTH);
                lblImg.setIcon(new ImageIcon(img));
            } else {
                lblImg.setText("Sin Imagen");
                lblImg.setForeground(Color.WHITE);
            }
        } catch (Exception e) {}

        JPanel pnlInfo = new JPanel();
        pnlInfo.setLayout(new BoxLayout(pnlInfo, BoxLayout.Y_AXIS));
        pnlInfo.setOpaque(false);

        JLabel lblNom = new JLabel(p.getNombreProducto());
        lblNom.setFont(new Font("Serif", Font.BOLD, 26));
        lblNom.setForeground(EstiloVinos.DORADO); 

        JLabel lblDesc = new JLabel("<html><p style='width:180px'>" + p.getDescripcion() + "</p></html>");
        lblDesc.setFont(new Font("SansSerif", Font.PLAIN, 15));
        lblDesc.setForeground(EstiloVinos.HUESO);

        pnlInfo.add(Box.createVerticalGlue());
        pnlInfo.add(lblNom);
        pnlInfo.add(Box.createRigidArea(new Dimension(0, 10)));
        pnlInfo.add(lblDesc);
        pnlInfo.add(Box.createVerticalGlue());

        panelFicha.add(lblImg, BorderLayout.WEST);
        panelFicha.add(pnlInfo, BorderLayout.CENTER);

        panelFicha.revalidate();
        panelFicha.repaint();
    }
}