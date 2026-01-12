package org.example;

public class Main {
    public static void main(String[] args) {


        PedidoComida pedidoComida = new PedidoComida(
                111,
                "Los alerces 8541",
                "Comida Rapida"
        );

        PedidoEncomienda pedidoEncomienda = new PedidoEncomienda(
                98745,
                "Zañartu 369",
                "Carga Pesada"
        );

        PedidoExpress pedidoExpress = new PedidoExpress(
                321456,
                "Portugal 3541",
                "Farmacia"
        );


        pedidoComida.asignarRepartidor("Carlos Perez");
        pedidoEncomienda.asignarRepartidor("Pedro Alarcon");
        pedidoExpress.asignarRepartidor("Ana Cabrera");

        }
    }
