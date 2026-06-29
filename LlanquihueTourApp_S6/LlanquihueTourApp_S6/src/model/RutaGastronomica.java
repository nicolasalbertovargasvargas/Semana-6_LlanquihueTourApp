package model;

/**
 * Subclase que representa una ruta gastronómica ofrecida
 * por la agencia Llanquihue Tour.
 *
 * **Hereda de ServicioTuristico y agrega el atributo propio
 * numeroDeParadas. Usa super(...) en su constructor para
 * inicializar los atributos heredados y sobrescribe toString()
 * para mostrar la información completa.**
 *
 * @author Nicolás Vargas
 * 
 * @see ServicioTuristico
 */
public class RutaGastronomica extends ServicioTuristico {

    // 1.0 Atributo privado propio de RutaGastronomica
    /** 1.1 Número de paradas gastronómicas que incluye la ruta */
    private int numeroDeParadas;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar los atributos de la superclase.
     *
     * @param nombre          Nombre de la ruta
     * @param duracionHoras   Duración en horas
     * @param numeroDeParadas Número de paradas gastronómicas
     */
    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        // 2.1.1 Llamar al constructor de la superclase ServicioTuristico
        super(nombre, duracionHoras);
        // 2.1.2 Asignar atributo propio
        this.numeroDeParadas = numeroDeParadas;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public RutaGastronomica() {
        // 2.2.1 Llamar al constructor vacío de la superclase
        super();
        // 2.2.2 Valor por defecto
        this.numeroDeParadas = 0;
    }

    // =========================================================
    // 3.0 Getter
    // =========================================================

    /**
     * 3.1 Retorna el número de paradas de la ruta.
     *
     * @return Número de paradas
     */
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    // =========================================================
    // 4.0 Setter
    // =========================================================

    /**
     * 4.1 Establece el número de paradas de la ruta.
     *
     * @param numeroDeParadas Número de paradas
     */
    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    // =========================================================
    // 5.0 Método toString - sobrescritura
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     * Agrega el atributo propio al resultado del padre con super.toString().
     *
     * @return Cadena con información completa de la ruta gastronómica
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributo propio
        return "[RUTA GASTRONOMICA] "
             + super.toString()
             + " | Paradas: " + numeroDeParadas;
    }
}
