package org.example;

public class PedidoEncomienda extends Pedido{

    public PedidoEncomienda(int idPedido, String direccionEntrega, String tipoEntrega) {
        super(idPedido, direccionEntrega, tipoEntrega);
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("[Pedido de Encomienda]");
        DetallePedido();
        System.out.println("Asignando repartidor...");
        System.out.println("Validando peso y embalaje... OK");
        super.asignarRepartidor(nombreRepartidor);
        System.out.println("\n");

    }


}
