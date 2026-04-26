package CamposDeSolana;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DetallePedidoDAO {

    public int insertarDetalle(DetallePedido d) {
        String sql = "INSERT INTO detalle_pedido(id_pedido, id_producto, cantidad, precio_unitario, total) VALUES (?, ?, ?, ?, ?)";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return -1;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, d.getIdPedido());
            ps.setInt(2, d.getIdProducto());
            ps.setInt(3, d.getCantidad());
            ps.setDouble(4, d.getPrecioUnitario());
            ps.setDouble(5, d.getTotal());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar detalle ❌: " + e.getMessage());
        }

        return -1;
    }

    public List<DetallePedido> listarDetalles() {
        List<DetallePedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM detalle_pedido ORDER BY id_detalle";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return lista;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearDetalle(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar detalles ❌: " + e.getMessage());
        }

        return lista;
    }

    public List<DetallePedido> listarDetallesPorPedido(int idPedido) {
        List<DetallePedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM detalle_pedido WHERE id_pedido = ? ORDER BY id_detalle";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return lista;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idPedido);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearDetalle(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al listar detalles por pedido ❌: " + e.getMessage());
        }

        return lista;
    }

    public DetallePedido buscarDetallePorId(int id) {
        String sql = "SELECT * FROM detalle_pedido WHERE id_detalle = ?";
        DetallePedido d = null;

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
                    d = mapearDetalle(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar detalle ❌: " + e.getMessage());
        }

        return d;
    }

    private DetallePedido mapearDetalle(ResultSet rs) throws SQLException {
        DetallePedido d = new DetallePedido();
        d.setIdDetalle(rs.getInt("id_detalle"));
        d.setIdPedido(rs.getInt("id_pedido"));
        d.setIdProducto(rs.getInt("id_producto"));
        d.setCantidad(rs.getInt("cantidad"));
        d.setPrecioUnitario(rs.getDouble("precio_unitario"));
        d.setTotal(rs.getDouble("total"));
        return d;
    }
}