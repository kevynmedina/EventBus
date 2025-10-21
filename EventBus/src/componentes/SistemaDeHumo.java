package componentes;

import core.EventBus;
import events.BandaTocandoEvent;

public class SistemaDeHumo {

    public SistemaDeHumo(EventBus eventBus) {

        eventBus.suscribir(BandaTocandoEvent.class, this::onBandaTocando);
    }

    public void onBandaTocando(BandaTocandoEvent evento) {

        if (evento.nombreCancion().equals("Through the Fire and Flames")) {
            System.out.println("SISTEMA DE HUMO: Canción épica detectada. Disparando efectos de humo");
        }
    }
}