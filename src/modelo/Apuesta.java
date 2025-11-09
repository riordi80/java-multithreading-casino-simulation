package modelo;

/**
 * Representa una apuesta realizada por un jugador.
 * Puede ser de dos tipos: apuesta a un número concreto o apuesta a paridad (PAR/IMPAR).
 */
public class Apuesta {
    private final double importe;
    private final int numero;
    private final String paridad;

    /**
     * Crea una nueva apuesta.
     * @param importe cantidad apostada en euros
     * @param numero número apostado (1-36) o -1 si es apuesta a paridad
     * @param paridad "PAR", "IMPAR" o null si es apuesta a número
     */
    public Apuesta(double importe, int numero, String paridad) {
        this.importe = importe;
        this.numero = numero;
        this.paridad = paridad;
    }

    /**
     * @return el importe apostado en euros
     */
    public double getImporte() {
        return importe;
    }

    /**
     * @return el número apostado o -1 si es apuesta a paridad
     */
    public int getNumero() {
        return numero;
    }

    /**
     * @return "PAR", "IMPAR" o null si es apuesta a número
     */
    public String getParidad() {
        return paridad;
    }
}
