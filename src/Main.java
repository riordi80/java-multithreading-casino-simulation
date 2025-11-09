import modelo.*;
import estrategias.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que inicia la simulación del casino.
 * Crea la banca, los jugadores con diferentes estrategias y el croupier,
 * y arranca todos los hilos para ejecutar la simulación.
 */
public class Main {
    /**
     * Punto de entrada del programa.
     * Configura 12 jugadores (4 por cada estrategia), una banca con 50,000€
     * y un croupier que genera números cada 3 segundos.
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Banca banca = new Banca(50000);

        List<Jugador> jugadores = new ArrayList<>();
        Croupier croupier = new Croupier(3000, banca, jugadores);

        for (int i = 1; i <= 4; i++) {
            jugadores.add(new Jugador(i, 1000, banca, new EstrategiaNumero(10), croupier));
        }

        for (int i = 5; i <= 8; i++) {
            jugadores.add(new Jugador(i, 1000, banca, new EstrategiaParImpar(10), croupier));
        }

        for (int i = 9; i <= 12; i++) {
            jugadores.add(new Jugador(i, 1000, banca, new EstrategiaMartingala(10), croupier));
        }

        Thread hiloCroupier = new Thread(croupier);
        List<Thread> hilosJugadores = new ArrayList<>();

        for (Jugador jugador : jugadores) {
            Thread hilo = new Thread(jugador);
            hilosJugadores.add(hilo);
            hilo.start();
        }

        hiloCroupier.start();

        System.out.println("Simulación iniciada con 12 jugadores y 1 croupier");
        System.out.println("Jugadores 1-4: Apuesta a número");
        System.out.println("Jugadores 5-8: Apuesta a par/impar");
        System.out.println("Jugadores 9-12: Estrategia Martingala");
    }
}