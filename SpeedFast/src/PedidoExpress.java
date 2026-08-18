public class PedidoExpress extends Pedido {

    public PedidoExpress(String idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Compra Express");
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido Express]\nAsignando repartidor...\n→ Repartidor más cercano con disponibilidad inmediata encontrado.");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        asignarRepartidor(); // Llama a las validaciones
        System.out.println("→ Pedido asignado a " + nombreRepartidor + "\n");
    }
}