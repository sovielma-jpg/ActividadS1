public class Pedido {
    // Atributos privados
    private String idPedido;
    private String direccionEntrega;
    private String tipoPedido;

    // Constructor
    public Pedido(String idPedido, String direccionEntrega, String tipoPedido) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.tipoPedido = tipoPedido;
    }

    // Getters y Setters
    public String getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(String idPedido) {
        this.idPedido = idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public String getTipoPedido() {
        return tipoPedido;
    }

    public void setTipoPedido(String tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    // Método a sobrescribir
    public void asignarRepartidor() {
        System.out.println("Buscando un repartidor genérico para el pedido " + idPedido + "...");
    }

    // Método sobrecargado
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Asignando al repartidor " + nombreRepartidor + " al pedido " + idPedido + ".");
    }
}