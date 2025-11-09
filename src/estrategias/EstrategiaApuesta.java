package estrategias;

import modelo.Apuesta;

/**
 * Define el contrato que deben cumplir todas las estrategias de apuesta.
 * Permite implementar diferentes comportamientos de juego usando el patrón Strategy.
 */
public interface EstrategiaApuesta {
    /**
     * Crea una nueva apuesta según la estrategia implementada.
     * @return la apuesta creada
     */
    Apuesta crearApuesta();

    /**
     * Actualiza el estado interno de la estrategia tras conocer el resultado.
     * @param gano true si la apuesta anterior ganó, false si perdió
     */
    void actualizarTrasResultado(boolean gano);
}
