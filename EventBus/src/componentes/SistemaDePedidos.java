package componentes;

import core.EventBus;
import events.PedidoRealizadoEvent;

import java.util.List;


public class SistemaDePedidos {
    private final EventBus eventBus;

    public SistemaDePedidos(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public void crearPedido(String mesaId, String pedidoId, List<String> items) {
        System.out.println("SISTEMA DE PEDIDOS: Recibido pedido " + pedidoId + " de " + mesaId);
        PedidoRealizadoEvent evento = new PedidoRealizadoEvent(mesaId, pedidoId, items);


        eventBus.publicar(evento);
    }
}