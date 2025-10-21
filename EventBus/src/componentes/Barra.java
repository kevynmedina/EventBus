
package componentes;

import core.EventBus;
import events.BebidaServidaEvent;
import events.PedidoRealizadoEvent;

public class Barra {
    private final EventBus eventBus;

    public Barra(EventBus eventBus) {
        this.eventBus = eventBus;
        // Se suscribe a los eventos que le interesan.
        this.eventBus.suscribir(PedidoRealizadoEvent.class, this::onPedidoRealizado);
    }

    // Método handler que se ejecuta cuando se recibe un PedidoRealizadoEvent.
    public void onPedidoRealizado(PedidoRealizadoEvent evento) {
        // Simula la lógica de negocio (buscar bebidas en el pedido)
        for (String item : evento.items()) {
            if (item.equalsIgnoreCase("Cerveza") || item.equalsIgnoreCase("Vino")) {

                // Simulación.
                new Thread(() -> {
                    System.out.println("BARRA: Visto '" + item + "' en pedido " + evento.pedidoId() + ". Preparando...");
                    try {
                        Thread.sleep(2000); // Simula 2 segundos de preparación
                    } catch (InterruptedException e) {}

                    System.out.println("BARRA: ¡Bebida '" + item + "' lista para mesa " + evento.mesaId() + "!");

                    // Publica su propio evento cuando termina.
                    eventBus.publicar(new BebidaServidaEvent(evento.mesaId(), item));
                }).start();
            }
        }
    }
}