package estrategias;

import modelo.Apuesta;

import java.util.Random;

/**
 * Estrategia Martingala: apuesta a un número fijo, duplicando la apuesta tras cada pérdida.
 * Si gana, vuelve a la apuesta base. Si pierde, duplica el importe.
 * Es una estrategia arriesgada que puede llevar a grandes pérdidas.
 * Premio: 36 veces lo apostado.
 */
public class EstrategiaMartingala implements EstrategiaApuesta {
    private final double apuestaBase;
    private double ultimoImporte;
    private int numeroObjetivo;

    /**
     * Crea una estrategia Martingala.
     * @param apuestaBase importe inicial de la apuesta, al que se vuelve tras ganar
     */
    public EstrategiaMartingala(double apuestaBase) {
        this.apuestaBase = apuestaBase;
        this.ultimoImporte = apuestaBase;
        this.numeroObjetivo = new Random().nextInt(36) + 1;

    }

    @Override
    public Apuesta crearApuesta() {
        return new Apuesta(ultimoImporte, numeroObjetivo, null);
    }

    @Override
    public void actualizarTrasResultado(boolean gano) {
        if (gano) {
            ultimoImporte = apuestaBase;
        } else {
            ultimoImporte *= 2;
        }

    }
}
