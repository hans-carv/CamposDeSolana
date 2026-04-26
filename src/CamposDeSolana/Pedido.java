package CamposDeSolana;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pedido {

    private int idPedido;
    private int idCliente;
    private LocalDate fechaPedido;
    private LocalDate fechaEntrega;
    private String estado;


    private String telefonoContacto;
    private String emailContacto;
    private String ciudadEntrega;
    private String direccionEntrega;

    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_ENVIADO = "Enviado";
    public static final String ESTADO_ENTREGADO = "Entregado";

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Pedido() {
    }


    public Pedido(int idCliente, LocalDate fechaEntrega,
                  String telefonoContacto,
                  String emailContacto,
                  String ciudadEntrega,
                  String direccionEntrega) {

        this.idCliente = idCliente;
        this.fechaPedido = LocalDate.now();
        this.fechaEntrega = fechaEntrega;
        this.estado = ESTADO_PENDIENTE;

        this.telefonoContacto = telefonoContacto;
        this.emailContacto = emailContacto;
        this.ciudadEntrega = ciudadEntrega;
        this.direccionEntrega = direccionEntrega;
    }


    public Pedido(int idPedido, int idCliente, LocalDate fechaPedido,
                  LocalDate fechaEntrega, String estado,
                  String telefonoContacto,
                  String emailContacto,
                  String ciudadEntrega,
                  String direccionEntrega) {

        this.idPedido = idPedido;
        this.idCliente = idCliente;
        this.fechaPedido = fechaPedido;
        this.fechaEntrega = fechaEntrega;
        this.estado = estado;

        this.telefonoContacto = telefonoContacto;
        this.emailContacto = emailContacto;
        this.ciudadEntrega = ciudadEntrega;
        this.direccionEntrega = direccionEntrega;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public LocalDate getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(LocalDate fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (esEstadoValido(estado)) {
            this.estado = estado;
        } else {
            throw new IllegalArgumentException("Estado no válido.");
        }
    }



    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getEmailContacto() {
        return emailContacto;
    }

    public void setEmailContacto(String emailContacto) {
        this.emailContacto = emailContacto;
    }

    public String getCiudadEntrega() {
        return ciudadEntrega;
    }

    public void setCiudadEntrega(String ciudadEntrega) {
        this.ciudadEntrega = ciudadEntrega;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public String getFechaPedidoFormateada() {
        return fechaPedido != null ? fechaPedido.format(FORMATO) : "";
    }

    public String getFechaEntregaFormateada() {
        return fechaEntrega != null ? fechaEntrega.format(FORMATO) : "";
    }

    public static boolean esEstadoValido(String estado) {
        return ESTADO_PENDIENTE.equalsIgnoreCase(estado)
                || ESTADO_ENVIADO.equalsIgnoreCase(estado)
                || ESTADO_ENTREGADO.equalsIgnoreCase(estado);
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", idCliente=" + idCliente +
                ", fechaPedido=" + getFechaPedidoFormateada() +
                ", fechaEntrega=" + getFechaEntregaFormateada() +
                ", estado='" + estado + '\'' +
                ", telefonoContacto='" + telefonoContacto + '\'' +
                ", emailContacto='" + emailContacto + '\'' +
                ", ciudadEntrega='" + ciudadEntrega + '\'' +
                ", direccionEntrega='" + direccionEntrega + '\'' +
                '}';
    }
}
