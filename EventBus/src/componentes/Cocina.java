package componentes;

import core.EventBus;
import events.ComidaPreparadaEvent;
import events.PedidoRealizadoEvent;

public class Cocina {
    private final EventBus eventBus;

    public Cocina(EventBus eventBus) {
        this.eventBus = eventBus;
        this.eventBus.suscribir(PedidoRealizadoEvent.class, this::onPedidoRealizado);
    }

    public void onPedidoRealizado(PedidoRealizadoEvent evento) {
        // Simula la lógica de negocio.
        for (String item : evento.items()) {
            if (item.equalsIgnoreCase("Hamburguesa") || item.equalsIgnoreCase("Pizza")) {

                // Simula trabajo sin bloquear el bus
                new Thread(() -> {
                    System.out.println("COCINA: Visto '" + item + "' en pedido " + evento.pedidoId() + ". Cocinando...");
                    try {
                        Thread.sleep(5000); // Simula 5 segundos de cocina
                    } catch (InterruptedException e) {}

                    System.out.println("COCINA: ¡Comida '" + item + "' lista para pedido " + evento.pedidoId() + "!");

                    // Publica su propio evento.
                    eventBus.publicar(new ComidaPreparadaEvent(evento.pedidoId(), item));
                }).start();
            }
        }
    }
}