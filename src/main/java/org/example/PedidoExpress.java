package org.example;

public class PedidoExpress extends Pedido{

    public PedidoExpress(int idPedido, String direccionEntrega, String tipoEntrega) {
        super(idPedido, direccionEntrega, tipoEntrega);
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("[Pedido express]");
        DetallePedido();
        System.out.println("Asignando repartidor...");
        System.out.println("Repartidor mas cercano con disponibilidad inmediata encontrado");
        super.asignarRepartidor(nombreRepartidor);

    }



}
