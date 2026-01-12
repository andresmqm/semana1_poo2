package org.example;

public class Pedido {

    private int idPedido;
    private String direccionEntrega;
    private String tipoEntrega;

    public Pedido(int idPedido, String direccionEntrega, String tipoEntrega) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.tipoEntrega = tipoEntrega;
    }

    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Asignando repartidor...");
        System.out.println("Pedido asignado a " + nombreRepartidor);
    }

    public void DetallePedido() {
        System.out.println("ID Pedido: " + idPedido);
        System.out.println("Dirección: " + direccionEntrega);
        System.out.println("Tipo: " + tipoEntrega);
    }


    public int getIdPedido() {
        return idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public String getTipoEntrega() {
        return tipoEntrega;
    }
}




