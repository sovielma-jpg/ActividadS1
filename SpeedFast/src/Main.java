public class Main {
    public static void main(String[] args) {
        // Instancias de cada subclase
        Pedido p1 = new PedidoComida("COM-01", "Av. Providencia 1234");
        Pedido p2 = new PedidoEncomienda("ENC-02", "Calle Los Leones 567");
        Pedido p3 = new PedidoExpress("EXP-03", "Av. Las Condes 890");

        // Prueba invocando la versión SOBRECARGADA que recibe el nombre del repartidor
        p1.asignarRepartidor("Juan Pérez");
        p2.asignarRepartidor("Camila Soto");
        p3.asignarRepartidor("Luis Díaz");
    }
}