package CamposDeSolana;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {


    public int insertarCliente(Cliente c) {
        String sql = "INSERT INTO cliente(nombre_completo) VALUES (?)";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return -1;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, c.getNombreCompleto());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar cliente ❌: " + e.getMessage());
        }

        return -1;
    }


    public List<Cliente> listarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente, nombre_completo FROM cliente ORDER BY id_cliente";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return lista;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNombreCompleto(rs.getString("nombre_completo"));
                lista.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar clientes ❌: " + e.getMessage());
        }

        return lista;
    }


    public Cliente buscarClientePorId(int id) {
        String sql = "SELECT id_cliente, nombre_completo FROM cliente WHERE id_cliente = ?";
        Cliente c = null;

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
                    c = new Cliente();
                    c.setIdCliente(rs.getInt("id_cliente"));
                    c.setNombreCompleto(rs.getString("nombre_completo"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar cliente ❌: " + e.getMessage());
        }

        return c;
    }


    public boolean actualizarCliente(Cliente c) {
        String sql = "UPDATE cliente SET nombre_completo = ? WHERE id_cliente = ?";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return false;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNombreCompleto());
            ps.setInt(2, c.getIdCliente());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente ❌: " + e.getMessage());
            return false;
        }
    }


    public boolean eliminarCliente(int id) {
        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return false;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente ❌: " + e.getMessage());
            return false;
        }
    }
}
