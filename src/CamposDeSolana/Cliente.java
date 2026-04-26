package CamposDeSolana;

public class Cliente {

    private int idCliente;
    private String nombreCompleto;

    public Cliente() {
    }


    public Cliente(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }


    public Cliente(int idCliente, String nombreCompleto) {
        this.idCliente = idCliente;
        this.nombreCompleto = nombreCompleto;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                '}';
    }
}
