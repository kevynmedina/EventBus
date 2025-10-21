
package componentes;

import core.EventBus;
import events.BandaTocandoEvent;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class Banda {
    private final EventBus eventBus;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private boolean proximaCancionEpica = false;

    public Banda(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public void iniciarConcierto() {
        System.out.println("BANDA: ¡Iniciando concierto!");
        scheduler.scheduleAtFixedRate(this::tocarCancion, 0, 10, TimeUnit.SECONDS);
    }

    public void detenerConcierto() {
        scheduler.shutdown();
        System.out.println("BANDA: ¡Fin del concierto!");
    }

    private void tocarCancion() {
        BandaTocandoEvent evento;

        // Alterna entre una canción normal y la canción épica para el bonus
        if (proximaCancionEpica) {
            evento = new BandaTocandoEvent(
                    "DragonForce",
                    "Through the Fire and Flames",
                    450
            );
        } else {
            evento = new BandaTocandoEvent(
                    "Los Seguidores de Dijkstra",
                    "El Algoritmo del Amor",
                    180
            );
        }

        proximaCancionEpica = !proximaCancionEpica;

        System.out.println("BANDA: Tocando ahora: " + evento.nombreCancion());
        eventBus.publicar(evento);
    }
}