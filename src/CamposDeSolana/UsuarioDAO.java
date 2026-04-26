package CamposDeSolana;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsuarioDAO {

	
    public int insertarUsuario(Usuario u) {
        String sql = "INSERT INTO usuario(id_cliente, username, password) VALUES (?, ?, ?)";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return -1;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, u.getIdCliente());
            ps.setString(2, u.getUsername());
            ps.setString(3, u.getPassword());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar usuario ❌: " + e.getMessage());
        }

        return -1;
    }


    public Usuario login(String username, String password) {
        String sql = "SELECT * FROM usuario WHERE username = ? AND password = ?";
        Usuario usuario = null;

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return null;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setIdCliente(rs.getInt("id_cliente"));
                    usuario.setUsername(rs.getString("username"));
                    usuario.setPassword(rs.getString("password"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al iniciar sesión ❌: " + e.getMessage());
        }

        return usuario;
    }


    public boolean existeUsername(String username) {
        String sql = "SELECT id_usuario FROM usuario WHERE username = ?";

        Connection cn = Conexion.getConexion();

        if (cn == null) {
            System.out.println("Error: conexión nula ❌");
            return true;
        }

        try (cn;
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Error al verificar username ❌: " + e.getMessage());
            return true;
        }
    }
}
