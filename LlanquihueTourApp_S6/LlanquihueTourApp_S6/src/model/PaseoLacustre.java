package model;

/**
 * Subclase que representa un paseo lacustre ofrecido
 * por la agencia Llanquihue Tour.
 *
 * **Hereda de ServicioTuristico y agrega el atributo propio
 * tipoEmbarcacion. Usa super(...) en su constructor para
 * inicializar los atributos heredados y sobrescribe toString()
 * para mostrar la información completa.**
 *
 * @author Nicolás Vargas
 * 
 * @see ServicioTuristico
 */
public class PaseoLacustre extends ServicioTuristico {

    // 1.0 Atributo privado propio de PaseoLacustre
    /** 1.1 Tipo de embarcación utilizada en el paseo */
    private String tipoEmbarcacion;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar los atributos de la superclase.
     *
     * @param nombre           Nombre del paseo
     * @param duracionHoras    Duración en horas
     * @param tipoEmbarcacion  Tipo de embarcación utilizada
     */
    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        // 2.1.1 Llamar al constructor de la superclase ServicioTuristico
        super(nombre, duracionHoras);
        // 2.1.2 Asignar atributo propio
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public PaseoLacustre() {
        // 2.2.1 Llamar al constructor vacío de la superclase
        super();
        // 2.2.2 Valor por defecto
        this.tipoEmbarcacion = "";
    }

    // =========================================================
    // 3.0 Getter
    // =========================================================

    /**
     * 3.1 Retorna el tipo de embarcación del paseo.
     *
     * @return Tipo de embarcación
     */
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    // =========================================================
    // 4.0 Setter
    // =========================================================

    /**
     * 4.1 Establece el tipo de embarcación del paseo.
     *
     * @param tipoEmbarcacion Tipo de embarcación
     */
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    // =========================================================
    // 5.0 Método toString - sobrescritura
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     * Agrega el atributo propio al resultado del padre con super.toString().
     *
     * @return Cadena con información completa del paseo lacustre
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributo propio
        return "[PASEO LACUSTRE] "
             + super.toString()
             + " | Embarcacion: " + tipoEmbarcacion;
    }
}
