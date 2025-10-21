package core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class EventBus {

    private final Map<Class<?>, List<Consumer<Object>>> suscriptores = new HashMap<>();


    public <T> void suscribir(Class<T> eventType, Consumer<T> suscriptor) {

        suscriptores.computeIfAbsent(eventType, k -> new ArrayList<>())
                .add((Consumer<Object>) suscriptor);
        System.out.println("EVENTBUS: Nuevo suscriptor registrado para " + eventType.getSimpleName());
    }

    public <T> void desuscribir(Class<T> eventType, Consumer<T> suscriptor) {
        List<Consumer<Object>> lista = suscriptores.get(eventType);
        if (lista != null) {
            lista.remove((Consumer<Object>) suscriptor);
        }
    }

    public void publicar(Object evento) {
        Class<?> eventType = evento.getClass();

        System.out.println("EVENTBUS: Publicando evento: " + eventType.getSimpleName());

        // Busca los suscriptores para este tipo de evento.
        List<Consumer<Object>> listaDeSuscriptores = suscriptores.get(eventType);

        if (listaDeSuscriptores != null) {
            // Notifica a cada suscriptor
            for (Consumer<Object> suscriptor : listaDeSuscriptores) {
                try {
                    suscriptor.accept(evento);
                } catch (Exception e) {
                    System.err.println("EVENTBUS: Error al notificar al suscriptor: " + e.getMessage());
                }
            }
        }
    }
}