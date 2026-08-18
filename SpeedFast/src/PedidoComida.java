public class PedidoComida extends Pedido {

    public PedidoComida(String idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Comida");
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido Comida]\nAsignando repartidor...\n→ Verificando mochila térmica... OK");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        asignarRepartidor(); // Llama a las validaciones
        System.out.println("→ Pedido asignado a " + nombreRepartidor + "\n");
    }
}