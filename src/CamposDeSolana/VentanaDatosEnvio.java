package CamposDeSolana;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class VentanaDatosEnvio extends JFrame {

    public VentanaDatosEnvio() {
        setTitle("Datos de Entrega - Campos de Solana");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));

        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setBackground(EstiloVinos.VINO);
        
        JLabel lblGracias = new JLabel("<html><center>¡Gracias por<br>su compra!</center></html>");
        lblGracias.setFont(new Font("Serif", Font.BOLD, 40));
        lblGracias.setForeground(EstiloVinos.DORADO);
        panelIzquierdo.add(lblGracias);

        JPanel panelDerecho = new JPanel(new GridBagLayout());
        panelDerecho.setBackground(EstiloVinos.HUESO);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 20, 10, 20);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel t = new JLabel("INFORMACIÓN DE ENVÍO", SwingConstants.CENTER);
        t.setFont(new Font("Serif", Font.BOLD, 22));
        t.setForeground(EstiloVinos.VINO);
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panelDerecho.add(t, g);

        g.gridwidth = 1; g.gridy = 1;
        panelDerecho.add(new JLabel("Teléfono de Contacto:"), g);
        g.gridx = 1;
        JTextField txtTel = new JTextField(15);
        panelDerecho.add(txtTel, g);

        g.gridx = 0; g.gridy = 2;
        panelDerecho.add(new JLabel("Email:"), g);
        g.gridx = 1;
        JTextField txtMail = new JTextField(15);
        panelDerecho.add(txtMail, g);

        g.gridx = 0; g.gridy = 3;
        panelDerecho.add(new JLabel("Departamento:"), g);
        g.gridx = 1;
        String[] depto = {"La Paz", "Cochabamba", "Santa Cruz", "Tarija", "Oruro", "Potosí", "Chuquisaca", "Beni", "Pando"};
        JComboBox<String> comboDepto = new JComboBox<>(depto);
        panelDerecho.add(comboDepto, g);

        g.gridx = 0; g.gridy = 4;
        panelDerecho.add(new JLabel("Dirección exacta:"), g);
        g.gridx = 1;
        JTextField txtDir = new JTextField(15);
        panelDerecho.add(txtDir, g);

        g.gridx = 0; g.gridy = 5;
        panelDerecho.add(new JLabel("Fecha (DD/MM/AAAA):"), g);
        g.gridx = 1;
        JTextField txtFecha = new JTextField(15);
        txtFecha.putClientProperty("JTextField.placeholderText", "Ej: 25/12/2026");
        panelDerecho.add(txtFecha, g);

        g.gridx = 0; g.gridy = 6; g.gridwidth = 2;
        JButton btnConfirmar = EstiloVinos.botonBordeado("FINALIZAR PEDIDO");
        btnConfirmar.addActionListener(e -> {

            String tel = txtTel.getText().trim();
            String mail = txtMail.getText().trim();
            String dir = txtDir.getText().trim();
            String fechaStr = txtFecha.getText().trim();
            String ciudad = comboDepto.getSelectedItem().toString();

            if(tel.isEmpty() || mail.isEmpty() || dir.isEmpty() || fechaStr.isEmpty()){
                JOptionPane.showMessageDialog(this, "Por favor rellene todos los campos del formulario.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!tel.matches("^[0-9]{8}$")) {
                JOptionPane.showMessageDialog(this, "El teléfono debe contener exactamente 8 números (sin espacios ni letras).", "Teléfono Inválido", JOptionPane.WARNING_MESSAGE);
                txtTel.requestFocus();
                return;
            }
            
            if (!mail.matches("^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+)+\\.[A-Za-z]{2,}$")) {
                JOptionPane.showMessageDialog(this, "Introduzca un correo válido (ej: usuario@correo.com).", "Email Inválido", JOptionPane.WARNING_MESSAGE);
                txtMail.requestFocus();
                return;
            }
            
            if (!dir.matches("^(?=.*[a-zA-ZáéíóúÁÉÍÓÚñÑ])(?=.*[0-9]).+$")) {
                JOptionPane.showMessageDialog(this, "La dirección debe contener el nombre de la calle y el número.", "Dirección Incompleta", JOptionPane.WARNING_MESSAGE);
                txtDir.requestFocus();
                return;
            }

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaEntrega;
            
            try {
                fechaEntrega = LocalDate.parse(fechaStr, formato);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Formato de fecha incorrecto.\nPor favor use el formato DD/MM/AAAA (Ejemplo: 15/08/2026).", "Fecha Inválida", JOptionPane.WARNING_MESSAGE);
                txtFecha.requestFocus();
                return;
            }

            LocalDate fechaActual = LocalDate.now();
            int diasMinimos = 1;
            
            switch(ciudad) {
                case "La Paz":
                    diasMinimos = 1;
                    break;
                case "Cochabamba":
                case "Oruro":
                    diasMinimos = 2;
                    break;
                case "Santa Cruz":
                case "Potosí":
                case "Tarija":
                    diasMinimos = 3;
                    break;
                case "Chuquisaca":
                case "Beni":
                case "Pando":
                    diasMinimos = 4;
                    break;
            }

            LocalDate fechaMinima = fechaActual.plusDays(diasMinimos);

            if (fechaEntrega.isBefore(fechaMinima)) {
                JOptionPane.showMessageDialog(this, "Por temas de logística, el envío a " + ciudad + " tarda al menos " + diasMinimos + " día(s).\nPor favor, elija una fecha a partir del " + fechaMinima.format(formato) + ".", "Fecha Inválida", JOptionPane.WARNING_MESSAGE);
                txtFecha.requestFocus();
                return;
            }

            LocalDate limiteMaximo = fechaActual.plusMonths(3);
            if (fechaEntrega.isAfter(limiteMaximo)) {
                JOptionPane.showMessageDialog(this, "Solo aceptamos pedidos con un máximo de 3 meses de anticipación.\nLa fecha límite es: " + limiteMaximo.format(formato) + ".", "Fecha muy lejana", JOptionPane.WARNING_MESSAGE);
                txtFecha.requestFocus();
                return;
            }

            if (Sesion.idClienteLogueado == -1) {
                JOptionPane.showMessageDialog(this, "Error crítico: No se encontró la sesión del cliente.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            PedidoDAO pDao = new PedidoDAO();
            
            Pedido nuevoPedido = new Pedido(
                Sesion.idClienteLogueado, 
                fechaEntrega, 
                tel, 
                mail, 
                ciudad, 
                dir
            );

            int idPedidoGenerado = pDao.insertarPedido(nuevoPedido);

            if (idPedidoGenerado > 0) {
                
                DetallePedidoDAO dpDao = new DetallePedidoDAO();
                ProductoDAO prodDao = new ProductoDAO();
                boolean errorDetalles = false;

                for (ItemCarrito item : Sesion.carrito) {
                    Producto prod = item.getProducto();
                    
                    double totalItem = item.getCantidad() * prod.getPrecio();
                    
                    DetallePedido detalle = new DetallePedido(
                        idPedidoGenerado, 
                        prod.getIdProducto(), 
                        item.getCantidad(), 
                        prod.getPrecio(),
                        totalItem
                    );
                    
                    int res = dpDao.insertarDetalle(detalle);
                    
                    if (res == -1) {
                        errorDetalles = true;
                    } else {
                        int stockActual = prodDao.obtenerStock(prod.getIdProducto());
                        int nuevoStock = stockActual - item.getCantidad();
                        prodDao.actualizarStock(prod.getIdProducto(), nuevoStock);
                    }
                }

                if (errorDetalles) {
                    JOptionPane.showMessageDialog(this, "El pedido se creó, pero hubo un error al guardar algunos productos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "¡Pedido confirmado con éxito!\nSu factura n° " + idPedidoGenerado + " ha sido procesada.\nSerá entregado el: " + fechaEntrega.format(formato) + "\nEn la dirección: " + dir, "Compra Exitosa", JOptionPane.INFORMATION_MESSAGE);
                    
                    Sesion.carrito.clear();
                    
                    new MenuPrincipal().setVisible(true);
                    dispose();
                }

            } else {
                JOptionPane.showMessageDialog(this, "Ocurrió un error al procesar el pedido. Inténtelo de nuevo.", "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            }
        });
        panelDerecho.add(btnConfirmar, g);

        g.gridy = 7; 
        JButton btnAtras = EstiloVinos.botonBordeado("VOLVER AL CARRITO");
        btnAtras.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAtras.addActionListener(e -> { new VentanaCarrito().setVisible(true); dispose(); });
        panelDerecho.add(btnAtras, g);

        g.gridy = 8; 
        JButton btnCancelar = EstiloVinos.botonBordeado("CANCELAR PEDIDO");
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(e -> {
            int confirmacion = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro que desea cancelar la compra? Se vaciará su carrito.", 
                "Confirmar cancelación", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE);
            
            if (confirmacion == JOptionPane.YES_OPTION) {
                Sesion.carrito.clear();
                new MenuPrincipal().setVisible(true);
                dispose();
            }
        });
        panelDerecho.add(btnCancelar, g);

        add(panelIzquierdo);
        add(panelDerecho);
    }
}