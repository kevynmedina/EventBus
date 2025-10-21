// Archivo: events/ComidaPreparadaEvent.java
package events;

/**
 * Evento publicado por la Cocina cuando un plato está listo. [cite: 31, 37]
 */
public record ComidaPreparadaEvent(
        String pedidoId,
        String plato
) {}