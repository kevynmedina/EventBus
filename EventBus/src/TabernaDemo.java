import core.EventBus;
import componentes.*;
import java.util.Arrays;

public class TabernaDemo {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Iniciando simulación de El Gólem Alquímico");

        EventBus eventBus = new EventBus();

        SistemaDePedidos pedidos = new SistemaDePedidos(eventBus);
        Barra barra = new Barra(eventBus);
        Cocina cocina = new Cocina(eventBus);
        SistemaDeSonido sonido = new SistemaDeSonido(eventBus);
        PanelLED panel = new PanelLED(eventBus);
        Banda banda = new Banda(eventBus);
        SistemaDeHumo humo = new SistemaDeHumo(eventBus);

        System.out.println("Componentes creados y suscripciones registradas");
        // Inicia la música
        banda.iniciarConcierto();
        // Esperar para que empiece
        Thread.sleep(1000);

        // Simular el flujo principal
        System.out.println("\nSIMULACIÓN: Cliente realiza un pedido");
        pedidos.crearPedido(
                "Mesa 5",
                "pedido_123",
                Arrays.asList("Cerveza", "Hamburguesa")
        );

        // La Barra 2s y la Cocina 5s están trabajando.
        // La Banda cada 10s está tocando

        System.out.println("\n--- Simulación en curso.");

        // La barra termina en 2s
        // La cocina termina en 5s
        // La banda a tocar la siguiente canción 10s.
        Thread.sleep(10000);

        banda.detenerConcierto();
        System.out.println("\nFin de la simulación");

        System.exit(0);
    }
}