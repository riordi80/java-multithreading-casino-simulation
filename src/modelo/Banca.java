package modelo;

/**
 * Representa la banca del casino que gestiona el dinero compartido.
 * Esta clase es thread-safe, todos sus métodos son synchronized para
 * evitar condiciones de carrera cuando múltiples jugadores acceden simultáneamente.
 */
public class Banca {
    private double saldo;

    /**
     * Crea una nueva banca con el saldo inicial especificado.
     * @param saldoInicial el dinero inicial de la banca en euros
     */
    public Banca(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    /**
     * Obtiene el saldo actual de la banca de forma segura.
     * @return el saldo actual en euros
     */
    public synchronized double getSaldo() {
        return saldo;
    }

    /**
     * Recibe una apuesta perdida por un jugador, incrementando el saldo de la banca.
     * @param importe cantidad a añadir al saldo
     */
    public synchronized void recibirApuesta(double importe) {
        this.saldo += importe;
    }

    /**
     * Intenta pagar un premio a un jugador ganador.
     * Solo paga si la banca tiene suficiente dinero.
     * @param importe cantidad a pagar
     * @return true si se pudo pagar, false si no había suficiente dinero
     */
    public synchronized boolean pagarPremio(double importe) {
        if (importe <= this.saldo) {
            this.saldo -= importe;
            return true;
        }
        return false;
    }
}
