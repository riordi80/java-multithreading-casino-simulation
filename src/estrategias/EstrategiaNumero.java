package estrategias;

import modelo.Apuesta;

import java.util.Random;

/**
 * Estrategia que apuesta a números aleatorios del 1 al 36.
 * El importe de la apuesta es siempre fijo.
 * Premio: 36 veces lo apostado.
 */
public class EstrategiaNumero implements EstrategiaApuesta {
    private final double apuestaFija;

    /**
     * Crea una estrategia de apuesta a números.
     * @param apuestaFija importe fijo a apostar en cada ronda
     */
    public EstrategiaNumero(double apuestaFija) {
        this.apuestaFija = apuestaFija;
    }

    @Override
    public Apuesta crearApuesta() {
        Random rand = new Random();
        int numeroAleatorio = rand.nextInt(36) + 1;
        return new Apuesta(this.apuestaFija, numeroAleatorio, null);
    }

    @Override
    public void actualizarTrasResultado(boolean gano) {

    }
}
