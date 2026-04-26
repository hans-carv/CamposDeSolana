package CamposDeSolana;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaHistorial extends JFrame {
    
    public VentanaHistorial() {
        setTitle("Mi Historial de Compras - Campos de Solana");
        setSize(750, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(EstiloVinos.HUESO);
        setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(EstiloVinos.VINO);
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        JLabel t = new JLabel("TUS PEDIDOS", SwingConstants.CENTER);
        t.setFont(new Font("Serif", Font.BOLD, 22));
        t.setForeground(Color.WHITE);
        header.add(t);
        add(header, BorderLayout.NORTH);

        JPanel panelLista = new JPanel();
        panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));
        panelLista.setBackground(EstiloVinos.HUESO);
        panelLista.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        PedidoDAO pDao = new PedidoDAO();
        DetallePedidoDAO dpDao = new DetallePedidoDAO();
        ProductoDAO prodDao = new ProductoDAO();

        pDao.actualizarEstadosAutomaticos();

        List<Pedido> todosLosPedidos = pDao.listarPedidos();
        List<Pedido> misPedidos = new ArrayList<>();
        
        for (Pedido p : todosLosPedidos) {
            if (p.getIdCliente() == Sesion.idClienteLogueado) {
                misPedidos.add(p);
            }
        }

        if (misPedidos.isEmpty()) {
            JLabel vacio = new JLabel("No tienes compras registradas aún.");
            vacio.setFont(new Font("SansSerif", Font.PLAIN, 18));
            vacio.setAlignmentX(CENTER_ALIGNMENT);
            panelLista.add(vacio);
        } else {

            for (Pedido p : misPedidos) {
                
                JPanel cardPedido = new JPanel(new BorderLayout());
                cardPedido.setBackground(Color.WHITE);
                cardPedido.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
                ));
                cardPedido.setMaximumSize(new Dimension(650, 500));

                JPanel cardHeader = new JPanel(new BorderLayout());
                cardHeader.setOpaque(false);
                cardHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
                
                JLabel lblNumPedido = new JLabel("PEDIDO #" + p.getIdPedido());
                lblNumPedido.setFont(new Font("Serif", Font.BOLD, 18));
                lblNumPedido.setForeground(EstiloVinos.VINO);
                
                JLabel lblFecha = new JLabel("Llega el: " + p.getFechaEntregaFormateada());
                lblFecha.setFont(new Font("SansSerif", Font.ITALIC, 14));
                lblFecha.setForeground(Color.GRAY);

                cardHeader.add(lblNumPedido, BorderLayout.WEST);
                cardHeader.add(lblFecha, BorderLayout.EAST);
                cardPedido.add(cardHeader, BorderLayout.NORTH);

                JPanel itemsContainer = new JPanel();
                itemsContainer.setLayout(new BoxLayout(itemsContainer, BoxLayout.Y_AXIS));
                itemsContainer.setOpaque(false);

                List<DetallePedido> detalles = dpDao.listarDetallesPorPedido(p.getIdPedido());
                double totalDelPedido = 0.0;

                for (DetallePedido dp : detalles) {
                    JPanel filaItem = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
                    filaItem.setOpaque(false);

                    Producto productoReal = prodDao.buscarProductoPorId(dp.getIdProducto());

                    JLabel lblImg = new JLabel();
                    if (productoReal != null) {
                        try {
                            java.net.URL url = getClass().getResource(productoReal.getRutaImagen());
                            if (url != null) {
                                ImageIcon icon = new ImageIcon(url);
                                Image img = icon.getImage().getScaledInstance(25, 60, Image.SCALE_SMOOTH);
                                lblImg.setIcon(new ImageIcon(img));
                            }
                        } catch (Exception e) {}
                    }

                    String nombreProd = (productoReal != null) ? productoReal.getNombreProducto() : "Producto Desconocido";
                    
                    totalDelPedido += dp.getTotal();
                    
                    JLabel lblDetalle = new JLabel(dp.getCantidad() + "x " + nombreProd + " - " + String.format("%.2f BS", dp.getTotal()));
                    lblDetalle.setFont(new Font("SansSerif", Font.PLAIN, 16));
                    
                    filaItem.add(lblImg);
                    filaItem.add(lblDetalle);
                    itemsContainer.add(filaItem);
                }
                
                cardPedido.add(itemsContainer, BorderLayout.CENTER);

                JPanel cardFooter = new JPanel(new BorderLayout());
                cardFooter.setOpaque(false);
                cardFooter.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
                
                JLabel lblSumaTotal = new JLabel(String.format("Total Pagado: %.2f BS", totalDelPedido));
                lblSumaTotal.setFont(new Font("SansSerif", Font.BOLD, 16));
                lblSumaTotal.setForeground(EstiloVinos.VINO);

                String estadoStr = p.getEstado();
                JLabel lblEstado = new JLabel("Estado: " + estadoStr);
                lblEstado.setFont(new Font("SansSerif", Font.BOLD, 15));
                
                if(estadoStr.equalsIgnoreCase("Entregado")) {
                    lblEstado.setForeground(new Color(34, 139, 34));
                } else if(estadoStr.equalsIgnoreCase("Pendiente")) {
                    lblEstado.setForeground(new Color(204, 102, 0));
                } else {
                    lblEstado.setForeground(Color.BLUE);
                }
                
                cardFooter.add(lblSumaTotal, BorderLayout.WEST);
                cardFooter.add(lblEstado, BorderLayout.EAST);
                cardPedido.add(cardFooter, BorderLayout.SOUTH);

                panelLista.add(cardPedido);
                panelLista.add(Box.createRigidArea(new Dimension(0, 20)));
            }
        }

        JScrollPane scrollPane = new JScrollPane(panelLista);
        scrollPane.setBorder(null); 
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        JButton btnVolver = EstiloVinos.botonBordeado("VOLVER AL MENU");
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener(e -> { 
            new MenuPrincipal().setVisible(true); 
            dispose(); 
        });
        
        JPanel panelSur = new JPanel();
        panelSur.setBackground(EstiloVinos.HUESO);
        panelSur.setBorder(BorderFactory.createEmptyBorder(15, 0, 20, 0));
        panelSur.add(btnVolver);
        
        add(panelSur, BorderLayout.SOUTH);
    }
}