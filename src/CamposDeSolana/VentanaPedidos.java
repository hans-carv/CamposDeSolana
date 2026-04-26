package CamposDeSolana;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaPedidos extends JFrame {
    
    private JLabel lblImg;
    private JLabel lblNomVino;
    private JLabel lblDesc;
    
    private ProductoDAO pDao = new ProductoDAO();

    public VentanaPedidos() {
        setTitle("Añadir al Carrito - Campos de Solana");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new GridLayout(1, 2));

        Producto productoInicial = null;
        if (Sesion.vinoSeleccionado != null && !Sesion.vinoSeleccionado.isEmpty()) {
            productoInicial = pDao.buscarProductoPorNombre(Sesion.vinoSeleccionado);
        }

        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setBackground(EstiloVinos.VINO);
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        lblImg = new JLabel();
        lblImg.setAlignmentX(CENTER_ALIGNMENT);

        lblNomVino = new JLabel();
        lblNomVino.setFont(new Font("Serif", Font.BOLD, 28));
        lblNomVino.setForeground(Color.WHITE);
        lblNomVino.setAlignmentX(CENTER_ALIGNMENT);

        lblDesc = new JLabel();
        lblDesc.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblDesc.setForeground(new Color(230, 230, 230));
        lblDesc.setAlignmentX(CENTER_ALIGNMENT);

        if (productoInicial != null) {
            actualizarPanelIzquierdo(productoInicial);
        }

        panelIzquierdo.add(lblImg);
        panelIzquierdo.add(Box.createRigidArea(new Dimension(0, 20)));
        panelIzquierdo.add(lblNomVino);
        panelIzquierdo.add(Box.createRigidArea(new Dimension(0, 10)));
        panelIzquierdo.add(lblDesc);

        JPanel panelDerecho = new JPanel(new GridBagLayout());
        panelDerecho.setBackground(EstiloVinos.HUESO);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(15, 15, 15, 15);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0;

        JLabel t = new JLabel("DATOS DEL PRODUCTO", SwingConstants.CENTER);
        t.setFont(new Font("Serif", Font.BOLD, 22));
        t.setForeground(EstiloVinos.VINO); 
        g.gridwidth = 2; 
        panelDerecho.add(t, g);

        SpinnerNumberModel modeloSpinner = new SpinnerNumberModel(1, 1, 50, 1);
        JSpinner spinnerCant = new JSpinner(modeloSpinner);
        
        JButton btnAdd = EstiloVinos.botonBordeado("AÑADIR AL CARRITO");
        
        btnAdd.addActionListener(e -> {
            Producto prodElegido = pDao.buscarProductoPorNombre(lblNomVino.getText());
            int cantidadAAñadir = (int) spinnerCant.getValue();
            
            int cantidadYaEnCarrito = 0;
            ItemCarrito itemExistente = null;
            
            for (ItemCarrito item : Sesion.carrito) {
                if (item.getProducto().getNombreProducto().equals(prodElegido.getNombreProducto())) {
                    cantidadYaEnCarrito = item.getCantidad();
                    itemExistente = item;
                    break;
                }
            }
            

            if (cantidadYaEnCarrito + cantidadAAñadir > prodElegido.getStock()) {
                String mensaje = "El producto tiene solo " + prodElegido.getStock() + " de stock disponible.";
                
               
                if (cantidadYaEnCarrito > 0) {
                    mensaje += "\n(Ya tienes " + cantidadYaEnCarrito + " en tu carrito).";
                }
                
                JOptionPane.showMessageDialog(this, 
                    mensaje, 
                    "Stock Insuficiente", JOptionPane.WARNING_MESSAGE);
                return;
            }

            
            if (itemExistente != null) {
                itemExistente.sumarCantidad(cantidadAAñadir);
            } else {
                Sesion.carrito.add(new ItemCarrito(prodElegido, cantidadAAñadir));
            }
            
            JOptionPane.showMessageDialog(this, "Producto añadido al carrito exitosamente.", 
                                          "Carrito", JOptionPane.INFORMATION_MESSAGE);
            
            new VentanaCarrito().setVisible(true);
            dispose();
        });

        g.gridwidth = 1; 
        g.gridy = 1; 
        panelDerecho.add(new JLabel("Producto:"), g);
        
        g.gridx = 1; 
        JComboBox<String> combo = new JComboBox<>();
        
        List<Producto> catalogoReal = pDao.listarProductos();
        for (Producto p : catalogoReal) {
            combo.addItem(p.getNombreProducto());
        }
        
        combo.addActionListener(e -> {
            String seleccionado = combo.getSelectedItem().toString();
            Producto pActualizado = pDao.buscarProductoPorNombre(seleccionado);
            actualizarPanelIzquierdo(pActualizado);
            verificarStock(pActualizado, btnAdd, spinnerCant);
        });

        panelDerecho.add(combo, g);

        g.gridx = 0; 
        g.gridy = 2; 
        panelDerecho.add(new JLabel("Cantidad:"), g);
        g.gridx = 1; 
        panelDerecho.add(spinnerCant, g);

        g.gridx = 0; 
        g.gridy = 3; 
        g.gridwidth = 2;
        panelDerecho.add(btnAdd, g);

        g.gridy = 4;
        JButton btnVolver = EstiloVinos.botonBordeado("VOLVER AL CATALOGO");
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener(e -> { 
            new VentanaCatalogo().setVisible(true); 
            dispose(); 
        });
        panelDerecho.add(btnVolver, g);

        add(panelIzquierdo);
        add(panelDerecho);
        
        if (productoInicial != null) {
            combo.setSelectedItem(productoInicial.getNombreProducto());
            verificarStock(productoInicial, btnAdd, spinnerCant);
        }
    }

    private void actualizarPanelIzquierdo(Producto producto) {
        if (producto == null) return;
        
        try {
            java.net.URL url = getClass().getResource(producto.getRutaImagen()); 
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(200, 250, Image.SCALE_SMOOTH);
                lblImg.setIcon(new ImageIcon(img));
            } else {
                lblImg.setIcon(null);
                lblImg.setText("Sin imagen");
            }
        } catch (Exception e) {
            lblImg.setIcon(null);
            lblImg.setText("Imagen no encontrada");
        }
        
        lblNomVino.setText(producto.getNombreProducto());
        lblDesc.setText("<html><center>" + producto.getDescripcion() + "</center></html>");
    }

    private void verificarStock(Producto producto, JButton btn, JSpinner spinner) {
        if (producto == null) return;

        SpinnerNumberModel model = (SpinnerNumberModel) spinner.getModel();
        
        int cantidadYaEnCarrito = 0;
        for (ItemCarrito item : Sesion.carrito) {
            if (item.getProducto().getNombreProducto().equals(producto.getNombreProducto())) {
                cantidadYaEnCarrito = item.getCantidad();
                break;
            }
        }
        
        int stockRestante = producto.getStock() - cantidadYaEnCarrito;

        if (stockRestante <= 0) {
            btn.setText(producto.getStock() <= 0 ? "AGOTADO" : "LÍMITE EN CARRITO");
            btn.setEnabled(false);
            spinner.setEnabled(false);
            model.setValue(0);
            model.setMaximum(0);
        } else {
            btn.setText("AÑADIR AL CARRITO");
            btn.setEnabled(true);
            spinner.setEnabled(true);
            
            model.setMaximum(stockRestante);
            
            if ((int) model.getValue() > stockRestante) {
                model.setValue(stockRestante);
            } else if ((int) model.getValue() == 0) {
                model.setValue(1);
            }
        }
    }
}