package componentes;

import core.EventBus;
import events.BandaTocandoEvent;
import events.BebidaServidaEvent;
import events.ComidaPreparadaEvent;
import events.PedidoRealizadoEvent;


public class PanelLED {
    private final EventBus eventBus;

    public PanelLED(EventBus eventBus) {
        this.eventBus = eventBus;

        this.eventBus.suscribir(PedidoRealizadoEvent.class, this::onPedidoRealizado);
        this.eventBus.suscribir(BebidaServidaEvent.class, this::onBebidaServida);
        this.eventBus.suscribir(ComidaPreparadaEvent.class, this::onComidaPreparada);
        this.eventBus.suscribir(BandaTocandoEvent.class, this::onBandaTocando);
    }

    private void onPedidoRealizado(PedidoRealizadoEvent e) {
        System.out.println("[PANEL LED] ¡Nuevo pedido para Mesa " + e.mesaId() + "!");
    }

    private void onBebidaServida(BebidaServidaEvent e) {
        System.out.println("[PANEL LED] ¡" + e.bebida() + " servida en la Mesa " + e.mesaId() + "!");
    }

    private void onComidaPreparada(ComidaPreparadaEvent e) {
        System.out.println("[PANEL LED] ¡" + e.plato() + " lista para Pedido " + e.pedidoId() + "!");
    }

    private void onBandaTocando(BandaTocandoEvent e) {
        System.out.println("[PANEL LED] Ahora sonando: " + e.nombreCancion() + " por " + e.nombreBanda());
    }
}