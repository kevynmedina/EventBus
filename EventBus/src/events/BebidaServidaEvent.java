// Archivo: events/BebidaServidaEvent.java
package events;

/**
 * Evento publicado por la Barra cuando una bebida está lista. [cite: 30, 36]
 */
public record BebidaServidaEvent(
        String mesaId,
        String bebida
) {}