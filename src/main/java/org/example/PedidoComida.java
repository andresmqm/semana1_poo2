package org.example;

public class PedidoComida extends Pedido{

    public PedidoComida(int idPedido, String direccionEntrega, String tipoEntrega) {
        super(idPedido, direccionEntrega, tipoEntrega);
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("[Pedido de comida]");
        DetallePedido();
        System.out.println("Asignando repartidor...");
        System.out.println("Verificando mochila termica... OK");
        super.asignarRepartidor(nombreRepartidor);
        System.out.println("\n");

    }
}
