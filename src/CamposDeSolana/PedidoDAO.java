package CamposDeSolana;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public int insertarPedido(Pedido p) {
        String sql = "INSERT INTO pedido(id_cliente, fecha_pedido, fecha_entrega, estado, telefono_contacto, email_contacto, ciudad_entrega, direccion_entrega) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return -1;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, p.getIdCliente());
            ps.setDate(2, Date.valueOf(p.getFechaPedido()));
            ps.setDate(3, Date.valueOf(p.getFechaEntrega()));
            ps.setString(4, p.getEstado());
            ps.setString(5, p.getTelefonoContacto());
            ps.setString(6, p.getEmailContacto());
            ps.setString(7, p.getCiudadEntrega());
            ps.setString(8, p.getDireccionEntrega());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar pedido ❌: " + e.getMessage());
        }

        return -1;
    }

    public void actualizarEstadosAutomaticos() {
        String sqlEntregado = "UPDATE pedido SET estado = 'Entregado' WHERE CURRENT_DATE >= fecha_entrega AND estado != 'Entregado'";
        String sqlEnviado = "UPDATE pedido SET estado = 'Enviado' WHERE CURRENT_DATE > fecha_pedido AND estado = 'Pendiente'";
        
        Connection cn = Conexion.getConexion();
        if (cn == null) return;
        
        try (cn;
             PreparedStatement ps1 = cn.prepareStatement(sqlEntregado);
             PreparedStatement ps2 = cn.prepareStatement(sqlEnviado)) {
            
            ps1.executeUpdate();
            ps2.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Error actualizando estados automáticos ❌: " + e.getMessage());
        }
    }

    public List<Pedido> listarPedidos() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedido ORDER BY id_pedido";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return lista;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPedido(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar pedidos ❌: " + e.getMessage());
        }

        return lista;
    }

    public Pedido buscarPedidoPorId(int id) {
        String sql = "SELECT * FROM pedido WHERE id_pedido = ?";
        Pedido p = null;

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return null;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = mapearPedido(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar pedido ❌: " + e.getMessage());
        }

        return p;
    }

    public boolean actualizarEstadoPedido(int idPedido, String nuevoEstado) {
        if (!Pedido.esEstadoValido(nuevoEstado)) {
            System.out.println("Error: estado no válido ❌");
            return false;
        }

        String sql = "UPDATE pedido SET estado = ? WHERE id_pedido = ?";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return false;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, idPedido);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar estado del pedido ❌: " + e.getMessage());
            return false;
        }
    }

    public List<Pedido> listarPedidosPorEstado(String estado) {
        List<Pedido> lista = new ArrayList<>();

        if (!Pedido.esEstadoValido(estado)) {
            System.out.println("Error: estado no válido ❌");
            return lista;
        }

        String sql = "SELECT * FROM pedido WHERE estado = ? ORDER BY id_pedido";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return lista;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, estado);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPedido(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al listar pedidos por estado ❌: " + e.getMessage());
        }

        return lista;
    }

    private Pedido mapearPedido(ResultSet rs) throws SQLException {
        Pedido p = new Pedido();

        p.setIdPedido(rs.getInt("id_pedido"));
        p.setIdCliente(rs.getInt("id_cliente"));

        Date fechaPedidoSql = rs.getDate("fecha_pedido");
        Date fechaEntregaSql = rs.getDate("fecha_entrega");

        if (fechaPedidoSql != null) {
            p.setFechaPedido(fechaPedidoSql.toLocalDate());
        }

        if (fechaEntregaSql != null) {
            p.setFechaEntrega(fechaEntregaSql.toLocalDate());
        }

        p.setEstado(rs.getString("estado"));

        p.setTelefonoContacto(rs.getString("telefono_contacto"));
        p.setEmailContacto(rs.getString("email_contacto"));
        p.setCiudadEntrega(rs.getString("ciudad_entrega"));
        p.setDireccionEntrega(rs.getString("direccion_entrega"));

        return p;
    }
}