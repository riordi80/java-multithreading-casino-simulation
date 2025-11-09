package modelo;

import java.util.List;
import java.util.Random;

/**
 * Representa el croupier que genera números de la ruleta.
 * Ejecuta como hilo independiente, generando un número aleatorio cada cierto intervalo
 * y notificando a todos los jugadores usando wait/notifyAll.
 */
public class Croupier implements Runnable{
    private long intervaloMs;
    private Banca banca;
    private List<Jugador> jugadores;
    private int ultimoNumero;

    /**
     * Crea un nuevo croupier.
     * @param intervaloMs tiempo en milisegundos entre cada tirada (ej: 3000)
     * @param banca referencia a la banca del casino
     * @param jugadores lista de jugadores participantes
     */
    public Croupier(long intervaloMs, Banca banca, List<Jugador> jugadores) {
        this.intervaloMs = intervaloMs;
        this.banca = banca;
        this.jugadores = jugadores;
    }

    /**
     * Obtiene el último número generado por la ruleta.
     * @return número entre 0 y 36
     */
    public int getUltimoNumero() {
        return ultimoNumero;
    }

    @Override
    public void run() {
        Random rand = new Random();
        while (true) {
            try {
                Thread.sleep(intervaloMs);

                synchronized (this) {
                    int numeroAleatorio = rand.nextInt(37);
                    this.ultimoNumero = numeroAleatorio;
                    System.out.println("\n=== NUEVA TIRADA ===");
                    System.out.println("🎲 Número ganador: " + numeroAleatorio);
                    System.out.println("Banca: " + banca.getSaldo() + "€");

                    this.notifyAll();
                }
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
