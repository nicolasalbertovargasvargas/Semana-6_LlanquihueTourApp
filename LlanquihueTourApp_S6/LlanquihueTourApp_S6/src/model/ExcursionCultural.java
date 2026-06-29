package model;

/**
 * Subclase que representa una excursión cultural ofrecida
 * por la agencia Llanquihue Tour.
 *
 * **Hereda de ServicioTuristico y agrega el atributo propio
 * lugarHistorico. Usa super(...) en su constructor para
 * inicializar los atributos heredados y sobrescribe toString()
 * para mostrar la información completa.**
 *
 * @author Nicolás Vargas
 * 
 * @see ServicioTuristico
 */
public class ExcursionCultural extends ServicioTuristico {

    // 1.0 Atributo privado propio de ExcursionCultural
    /** 1.1 Lugar histórico que se visita en la excursión */
    private String lugarHistorico;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar los atributos de la superclase.
     *
     * @param nombre         Nombre de la excursión
     * @param duracionHoras  Duración en horas
     * @param lugarHistorico Lugar histórico que se visita
     */
    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        // 2.1.1 Llamar al constructor de la superclase ServicioTuristico
        super(nombre, duracionHoras);
        // 2.1.2 Asignar atributo propio
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public ExcursionCultural() {
        // 2.2.1 Llamar al constructor vacío de la superclase
        super();
        // 2.2.2 Valor por defecto
        this.lugarHistorico = "";
    }

    // =========================================================
    // 3.0 Getter
    // =========================================================

    /**
     * 3.1 Retorna el lugar histórico de la excursión.
     *
     * @return Lugar histórico
     */
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    // =========================================================
    // 4.0 Setter
    // =========================================================

    /**
     * 4.1 Establece el lugar histórico de la excursión.
     *
     * @param lugarHistorico Lugar histórico
     */
    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    // =========================================================
    // 5.0 Método toString - sobrescritura
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     * Agrega el atributo propio al resultado del padre con super.toString().
     *
     * @return Cadena con información completa de la excursión cultural
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributo propio
        return "[EXCURSION CULTURAL] "
             + super.toString()
             + " | Lugar Historico: " + lugarHistorico;
    }
}
