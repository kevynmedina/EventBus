// Archivo: events/BandaTocandoEvent.java
package events;

/**
 * Evento publicado por la Banda periódicamente cuando toca una canción. [cite: 32, 38]
 */
public record BandaTocandoEvent(
        String nombreBanda,
        String nombreCancion,
        int duracion
) {}