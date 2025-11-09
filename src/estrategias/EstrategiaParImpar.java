package estrategias;

import modelo.Apuesta;
import java.util.Random;

/**
 * Estrategia que apuesta aleatoriamente a PAR o IMPAR.
 * El importe de la apuesta es siempre fijo.
 * Premio: 2 veces lo apostado.
 */
public class EstrategiaParImpar implements EstrategiaApuesta {
    private final double apuestaFija;

    /**
     * Crea una estrategia de apuesta a paridad.
     * @param apuestaFija importe fijo a apostar en cada ronda
     */
    public EstrategiaParImpar(double apuestaFija) {
        this.apuestaFija = apuestaFija;
    }

    @Override
    public Apuesta crearApuesta() {
        Random rand = new Random();
        boolean esPar = rand.nextBoolean();
        String paridad;
        if (esPar) {
            paridad = "PAR";
        } else {
            paridad = "IMPAR";
        }
        return new Apuesta(apuestaFija, -1, paridad);
    }

    @Override
    public void actualizarTrasResultado(boolean gano) {

    }
}
