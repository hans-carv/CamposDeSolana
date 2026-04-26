package CamposDeSolana;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public int insertarProducto(Producto p) {

        String sql = "INSERT INTO producto(nombre_producto, tipo_vino, precio, stock, ruta_imagen, descripcion) VALUES (?, ?, ?, ?, ?, ?)";
        Connection cn = Conexion.getConexion();

        if (cn == null) return -1;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getNombreProducto());
            ps.setString(2, p.getTipoVino());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getRutaImagen());  
            ps.setString(6, p.getDescripcion()); 

            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar producto ❌: " + e.getMessage());
        }
        return -1;
    }

    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto ORDER BY id_producto";
        Connection cn = Conexion.getConexion();

        if (cn == null) return lista;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearProducto(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar productos ❌: " + e.getMessage());
        }
        return lista;
    }

    public Producto buscarProductoPorId(int id) {
        String sql = "SELECT * FROM producto WHERE id_producto = ?";
        Producto p = null;
        Connection cn = Conexion.getConexion();

        if (cn == null) return null;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) p = mapearProducto(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar producto ❌: " + e.getMessage());
        }
        return p;
    }
    

    public Producto buscarProductoPorNombre(String nombre) {
        String sql = "SELECT * FROM producto WHERE nombre_producto = ?";
        Producto p = null;
        Connection cn = Conexion.getConexion();

        if (cn == null) return null;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) p = mapearProducto(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar producto por nombre ❌: " + e.getMessage());
        }
        return p;
    }

    public boolean actualizarProducto(Producto p) {

        String sql = "UPDATE producto SET nombre_producto = ?, tipo_vino = ?, precio = ?, stock = ?, ruta_imagen = ?, descripcion = ? WHERE id_producto = ?";
        Connection cn = Conexion.getConexion();

        if (cn == null) return false;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getNombreProducto());
            ps.setString(2, p.getTipoVino());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getRutaImagen()); 
            ps.setString(6, p.getDescripcion()); 
            ps.setInt(7, p.getIdProducto());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto ❌: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarProducto(int id) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        Connection cn = Conexion.getConexion();

        if (cn == null) return false;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto ❌: " + e.getMessage());
            return false;
        }
    }

    public int obtenerStock(int idProducto) {
        String sql = "SELECT stock FROM producto WHERE id_producto = ?";
        Connection cn = Conexion.getConexion();
        if (cn == null) return -1;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("stock");
            }
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
        return -1;
    }

    public double obtenerPrecio(int idProducto) {
        String sql = "SELECT precio FROM producto WHERE id_producto = ?";
        Connection cn = Conexion.getConexion();
        if (cn == null) return -1;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble("precio");
            }
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); }
        return -1;
    }

    public boolean actualizarStock(int idProducto, int nuevoStock) {
        String sql = "UPDATE producto SET stock = ? WHERE id_producto = ?";
        Connection cn = Conexion.getConexion();
        if (cn == null) return false;

        try (cn; PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setInt(2, idProducto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.out.println("Error: " + e.getMessage()); return false;}
    }

    private Producto mapearProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("id_producto"));
        p.setNombreProducto(rs.getString("nombre_producto"));
        p.setTipoVino(rs.getString("tipo_vino"));
        p.setPrecio(rs.getDouble("precio"));
        p.setStock(rs.getInt("stock"));
        p.setRutaImagen(rs.getString("ruta_imagen"));  
        p.setDescripcion(rs.getString("descripcion"));
        return p;
    }
}