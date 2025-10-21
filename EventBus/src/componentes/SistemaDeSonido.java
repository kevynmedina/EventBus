package componentes;

import core.EventBus;
import events.BandaTocandoEvent;

public class SistemaDeSonido {
    private final EventBus eventBus;

    public SistemaDeSonido(EventBus eventBus) {
        this.eventBus = eventBus;
        this.eventBus.suscribir(BandaTocandoEvent.class, this::onBandaTocando);
    }

    public void onBandaTocando(BandaTocandoEvent evento) {
        System.out.println("SISTEMA DE SONIDO: Ajustando ecualizador para: " + evento.nombreCancion());
    }
}