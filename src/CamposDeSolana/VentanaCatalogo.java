package CamposDeSolana;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaCatalogo extends JFrame {
    
    public VentanaCatalogo() {
        setTitle("Catálogo Premium - Campos de Solana");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(EstiloVinos.HUESO);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(EstiloVinos.VINO);
        header.setPreferredSize(new Dimension(950, 80));

        JButton btnCarrito = new JButton();
        btnCarrito.setContentAreaFilled(false);
        btnCarrito.setBorderPainted(false);
        btnCarrito.setFocusPainted(false);
        btnCarrito.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        try {
            java.net.URL cartUrl = getClass().getResource("/res/carrito.png");
            if (cartUrl != null) {
                ImageIcon cartIcon = new ImageIcon(cartUrl);
                Image cImg = cartIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
                btnCarrito.setIcon(new ImageIcon(cImg));
            } else {
                btnCarrito.setText("🛒");
                btnCarrito.setForeground(Color.WHITE);
                btnCarrito.setFont(new Font("SansSerif", Font.PLAIN, 30));
            }
        } catch (Exception e) {}

        btnCarrito.addActionListener(e -> {
            if (Sesion.logueado) {
                new VentanaCarrito().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Debe iniciar sesión para acceder a su carrito.");
                new VentanaLogin().setVisible(true);
                dispose();
            }
        });

        JPanel panelEste = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        panelEste.setOpaque(false);
        panelEste.setPreferredSize(new Dimension(120, 80));
        panelEste.add(btnCarrito);

        JPanel panelOeste = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        panelOeste.setOpaque(false);
        panelOeste.setPreferredSize(new Dimension(300, 80));

        JLabel lblBanner = new JLabel();
        try {
            java.net.URL imgUrl = getClass().getResource("/res/letrado.png");
            if (imgUrl != null) {
                ImageIcon icon = new ImageIcon(imgUrl);
                Image img = icon.getImage().getScaledInstance(220, 50, Image.SCALE_SMOOTH);
                lblBanner.setIcon(new ImageIcon(img));
            } else {
                lblBanner.setText("CAMPOS DE SOLANA");
                lblBanner.setForeground(Color.WHITE);
                lblBanner.setFont(new Font("Serif", Font.ITALIC, 24));
            }
        } catch (Exception e) {}
        
        panelOeste.add(lblBanner);

        header.add(panelOeste, BorderLayout.WEST);
        header.add(panelEste, BorderLayout.EAST);
        
        add(header, BorderLayout.NORTH);


        JPanel grid = new JPanel(new GridLayout(0, 3, 20, 20));
        grid.setBackground(EstiloVinos.HUESO);	

        grid.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        ProductoDAO pDao = new ProductoDAO();
        List<Producto> catalogoReal = pDao.listarProductos();

        if (catalogoReal.isEmpty()) {
            JLabel lblVacio = new JLabel("No hay productos disponibles en el catálogo.");
            lblVacio.setFont(new Font("SansSerif", Font.ITALIC, 18));
            grid.add(lblVacio);
        } else {
            for (Producto p : catalogoReal) {
                grid.add(crearCardVino(p));
            }
        }

        JScrollPane scroll = new JScrollPane(grid);
        scroll.setBorder(null); 
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll, BorderLayout.CENTER);
        
        JButton btnVolver = EstiloVinos.botonBordeado("VOLVER");
        btnVolver.addActionListener(e -> { new MenuPrincipal().setVisible(true); dispose(); });

        JPanel panelSur = new JPanel();
        panelSur.setBackground(EstiloVinos.HUESO);
        panelSur.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        panelSur.add(btnVolver);
        
        add(panelSur, BorderLayout.SOUTH);
    }

    private JPanel crearCardVino(Producto producto) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.putClientProperty("FlatLaf.style", "arc: 30");

        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblImg = new JLabel();
        lblImg.setAlignmentX(CENTER_ALIGNMENT);
        try {
            java.net.URL url = getClass().getResource(producto.getRutaImagen());
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);

                Image img = icon.getImage().getScaledInstance(140, 190, Image.SCALE_SMOOTH);
                lblImg.setIcon(new ImageIcon(img));
            } else {
                lblImg.setText("Sin imagen");
            }
        } catch (Exception e) {
            lblImg.setText("Imagen no encontrada");
        }

        JLabel n = new JLabel(producto.getNombreProducto()); 
        n.setAlignmentX(CENTER_ALIGNMENT);

        n.setFont(new Font("Serif", Font.BOLD, 17));
        n.setForeground(EstiloVinos.VINO);
        
        JLabel p = new JLabel(String.format("%.2f BS", producto.getPrecio())); 
        p.setAlignmentX(CENTER_ALIGNMENT);
        p.setForeground(EstiloVinos.DORADO);

        p.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel lblStock = new JLabel();
        lblStock.setAlignmentX(CENTER_ALIGNMENT);
        lblStock.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JButton btn = EstiloVinos.botonBordeado("COMPRAR");
        btn.setAlignmentX(CENTER_ALIGNMENT);
        
        if (producto.getStock() <= 0) {
            lblStock.setText("Sin stock");
            lblStock.setForeground(EstiloVinos.DORADO);
            
            btn.setText("AGOTADO");
            btn.setEnabled(false);
            btn.setForeground(Color.GRAY);
        } else {
            lblStock.setText("Stock: " + producto.getStock() + " disponibles");
            lblStock.setForeground(EstiloVinos.DORADO);
            
            btn.addActionListener(e -> {
                Sesion.vinoSeleccionado = producto.getNombreProducto();
                if (Sesion.logueado) { 
                    new VentanaPedidos().setVisible(true);
                    dispose(); 
                }
                else { 
                    JOptionPane.showMessageDialog(this, "Debe iniciar sesión para comprar.");
                    new VentanaLogin().setVisible(true);
                    dispose(); 
                }
            });
        }

        card.add(lblImg);
        card.add(Box.createVerticalStrut(10));
        card.add(n); 
        card.add(Box.createVerticalStrut(5));
        card.add(p);
        card.add(Box.createVerticalStrut(5)); 
        card.add(lblStock);                    
        card.add(Box.createVerticalStrut(10));
        card.add(btn); 
        
        return card;
    }
}