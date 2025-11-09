package modelo;

import estrategias.EstrategiaApuesta;

/**
 * Representa un jugador del casino que realiza apuestas según una estrategia.
 * Cada jugador es un hilo independiente que espera a que el croupier genere números
 * y evalúa sus apuestas de forma autónoma.
 */
public class Jugador implements Runnable {

    private int id;
    private double saldo;
    private Banca banca;
    private EstrategiaApuesta estrategia;
    private Croupier croupier;

    /**
     * Crea un nuevo jugador.
     * @param id identificador único del jugador
     * @param saldoInicial dinero inicial en euros
     * @param banca referencia a la banca compartida
     * @param estrategia estrategia de apuestas a utilizar
     * @param croupier referencia al croupier para sincronización
     */
    public Jugador(int id, double saldoInicial, Banca banca, EstrategiaApuesta estrategia, Croupier croupier) {
        this.id = id;
        this.saldo = saldoInicial;
        this.banca = banca;
        this.estrategia = estrategia;
        this.croupier = croupier;
    }

    /**
     * Obtiene el saldo actual del jugador.
     * @return saldo en euros
     */
    public double getSaldo() {
        return saldo;
    }

    public boolean evaluarApuesta(Apuesta apuesta, int numeroSalido) {
        if (numeroSalido == 0) {
            return false;
        }
        if (apuesta.getNumero() != -1) {
            if (apuesta.getNumero() == numeroSalido) {
                return true;
            }
        }
        if (apuesta.getParidad() != null) {
            boolean numeroEsPar = numeroSalido % 2 == 0;
            if (numeroEsPar && apuesta.getParidad().equals("PAR")) {
                return true;
            }
            if (!numeroEsPar && apuesta.getParidad().equals("IMPAR")) {
                return true;
            }
        }
        return false;
    }

    public double calcularGanancia(Apuesta apuesta) {
        if (apuesta.getNumero() != -1) {
            return apuesta.getImporte() * 36;
        }
        if (apuesta.getParidad() != null) {
            return apuesta.getImporte() * 2;
        }
        return 0;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (croupier) {
                try {
                    croupier.wait();
                } catch (InterruptedException e) {
                    break;
                }
            }

            if (saldo <= 0) {
                System.out.println("Jugador " + id + " se ha quedado sin dinero. Sale del juego.");
                break;
            }

            Apuesta apuesta = estrategia.crearApuesta();

            if (apuesta.getImporte() > saldo) {
                System.out.println("Jugador " + id + " no tiene suficiente dinero para apostar.");
                continue;
            }

            saldo -= apuesta.getImporte();
            banca.recibirApuesta(apuesta.getImporte());

            int numeroSalido = croupier.getUltimoNumero();
            boolean gano = evaluarApuesta(apuesta, numeroSalido);

            if (gano) {
                double ganancia = calcularGanancia(apuesta);
                boolean cobrado = banca.pagarPremio(ganancia);

                if (cobrado) {
                    saldo += ganancia;
                    System.out.println("Jugador " + id + " GANA " + ganancia + "€. Nuevo saldo: " + saldo + "€");
                } else {
                    System.out.println("La banca no puede pagar a Jugador " + id);
                }
            } else {
                System.out.println("Jugador " + id + " pierde " + apuesta.getImporte() + "€. Saldo: " + saldo + "€");
            }

            estrategia.actualizarTrasResultado(gano);
        }
    }
}
