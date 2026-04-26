package CamposDeSolana;

import javax.swing.*;
import java.awt.*;

public class VentanaCarrito extends JFrame {

    public VentanaCarrito() {
        setTitle("Mi Carrito - Campos de Solana");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(EstiloVinos.HUESO);
        setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(EstiloVinos.VINO);
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        JLabel lblTitulo = new JLabel("RESUMEN DE SU CARRITO");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo);
        add(header, BorderLayout.NORTH);

        JPanel panelLista = new JPanel();
        panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));
        panelLista.setBackground(EstiloVinos.HUESO);
        panelLista.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        double totalPagar = 0;

        if (Sesion.carrito.isEmpty()) {
            JLabel vacio = new JLabel("Su carrito está vacío.");
            vacio.setFont(new Font("SansSerif", Font.PLAIN, 18));
            vacio.setAlignmentX(CENTER_ALIGNMENT);
            panelLista.add(vacio);
        } else {
            for (ItemCarrito item : Sesion.carrito) {
                JPanel fila = new JPanel(new BorderLayout());
                fila.setBackground(Color.WHITE);
                fila.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 220)),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
                fila.setMaximumSize(new Dimension(680, 100));

                JPanel panelInfo = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
                panelInfo.setOpaque(false);

                JLabel lblImg = new JLabel();
                try {
                    java.net.URL url = getClass().getResource(item.getProducto().getRutaImagen());
                    if (url != null) {
                        ImageIcon icon = new ImageIcon(url);
                        Image img = icon.getImage().getScaledInstance(40, 60, Image.SCALE_SMOOTH);
                        lblImg.setIcon(new ImageIcon(img));
                    }
                } catch (Exception e) {}

                JLabel lblVino = new JLabel(item.getProducto().getNombreProducto());
                lblVino.setFont(new Font("Serif", Font.BOLD, 16));
                
                panelInfo.add(lblImg);
                panelInfo.add(lblVino);

                JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
                panelAcciones.setOpaque(false);

                JSpinner spinner = new JSpinner(new SpinnerNumberModel(item.getCantidad(), 1, 100, 1));
                spinner.setPreferredSize(new Dimension(50, 30));
                
                spinner.addChangeListener(e -> {
                    int nuevaCantidad = (int) spinner.getValue();
                    int stockDisponible = item.getProducto().getStock();

                    if (nuevaCantidad > stockDisponible) {
                        JOptionPane.showMessageDialog(this, 
                            "El producto tiene solo " + stockDisponible + " de stock disponible.", 
                            "Stock Insuficiente", JOptionPane.WARNING_MESSAGE);
                        
                        spinner.setValue(stockDisponible);
                        return; 
                    }

                    item.setCantidad(nuevaCantidad);
                    new VentanaCarrito().setVisible(true);
                    dispose();
                });

                double precioUnitario = item.getProducto().getPrecio();
                double subtotal = precioUnitario * item.getCantidad();
                totalPagar += subtotal;

                JLabel lblSubtotal = new JLabel(String.format("%.2f BS", subtotal));
                lblSubtotal.setFont(new Font("SansSerif", Font.BOLD, 16));
                lblSubtotal.setForeground(EstiloVinos.DORADO);

                JButton btnEliminar = new JButton("X");
                btnEliminar.setForeground(Color.RED);
                btnEliminar.setContentAreaFilled(false);
                btnEliminar.addActionListener(e -> {
                    Sesion.carrito.remove(item);
                    new VentanaCarrito().setVisible(true);
                    dispose();
                });

                panelAcciones.add(new JLabel("Cant:"));
                panelAcciones.add(spinner);
                panelAcciones.add(lblSubtotal);
                panelAcciones.add(btnEliminar);

                fila.add(panelInfo, BorderLayout.WEST);
                fila.add(panelAcciones, BorderLayout.EAST);
                
                panelLista.add(fila);
                panelLista.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }

        JScrollPane scroll = new JScrollPane(panelLista);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridLayout(2, 1));
        panelInferior.setBackground(EstiloVinos.HUESO);

        JPanel panelTotal = new JPanel(new FlowLayout(FlowLayout.RIGHT, 40, 10));
        panelTotal.setOpaque(false);
        JLabel lblT = new JLabel(String.format("TOTAL: %.2f BS", totalPagar));
        lblT.setFont(new Font("Serif", Font.BOLD, 22));
        panelTotal.add(lblT);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setOpaque(false);
        

        JButton btnVaciar = EstiloVinos.botonBordeado("VACIAR CARRITO");
        btnVaciar.addActionListener(e -> {
            if (!Sesion.carrito.isEmpty()) {
                int confirmacion = JOptionPane.showConfirmDialog(this, 
                    "¿Está seguro de que desea eliminar todos los productos de su carrito?", 
                    "Confirmar vaciado", 
                    JOptionPane.YES_NO_OPTION, 
                    JOptionPane.WARNING_MESSAGE);
                
                if (confirmacion == JOptionPane.YES_OPTION) {
                    Sesion.carrito.clear();
                    new VentanaCarrito().setVisible(true);
                    dispose();
                }
            } else {
                JOptionPane.showMessageDialog(this, "El carrito ya está vacío.", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JButton btnSeguir = EstiloVinos.botonBordeado("SEGUIR COMPRANDO");
        btnSeguir.addActionListener(e -> { new VentanaCatalogo().setVisible(true); dispose(); });

        JButton btnFinalizar = EstiloVinos.botonBordeado("CONTINUAR");
        btnFinalizar.addActionListener(e -> {
            if (Sesion.carrito.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El carrito está vacío.");
            } else {
                new VentanaDatosEnvio().setVisible(true);
                dispose();
            }
        });


        panelBotones.add(btnVaciar);
        panelBotones.add(btnSeguir);
        panelBotones.add(btnFinalizar);

        panelInferior.add(panelTotal);
        panelInferior.add(panelBotones);
        add(panelInferior, BorderLayout.SOUTH);
    }
}