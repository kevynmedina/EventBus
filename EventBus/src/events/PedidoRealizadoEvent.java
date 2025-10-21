// Archivo: events/PedidoRealizadoEvent.java
package events;

import java.util.List;

/**
 * Evento publicado cuando un cliente realiza un nuevo pedido. [cite: 29]
 * Contiene toda la información necesaria para que la cocina y la barra procesen. 
 */
public record PedidoRealizadoEvent(
        String mesaId,
        String pedidoId,
        List<String> items
) {}