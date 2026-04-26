package CamposDeSolana;

public class Usuario
{

    private int idUsuario;
    private int idCliente;
    private String username;
    private String password;

    public Usuario() {
    }

    public Usuario(int idCliente, String username, String password) {
        this.idCliente = idCliente;
        this.username = username;
        this.password = password;
    }


    public Usuario(int idUsuario, int idCliente, String username, String password) {
        this.idUsuario = idUsuario;
        this.idCliente = idCliente;
        this.username = username;
        this.password = password;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", idCliente=" + idCliente +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
