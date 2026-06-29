package model;

/**
 * Clase base (super clase) que representa un servicio turístico genérico
 * ofrecido por la agencia Llanquihue Tour.
 *
 * **Contiene los atributos comunes a todos los tipos de servicios:
 * nombre y duración en horas. Las subclases heredan estos atributos
 * y agregan los propios de su categoría.**
 *
 * @author Nicolás Vargas
 * 
 */
public class ServicioTuristico {

    // 1.0 Atributos privados de la superclase
    /** 1.1 Nombre del servicio turístico */
    private String nombre;

    /** 1.2 Duración del servicio en horas */
    private int duracionHoras;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre        Nombre del servicio
     * @param duracionHoras Duración en horas
     */
    public ServicioTuristico(String nombre, int duracionHoras) {
        // 2.1.1 Asignar nombre
        this.nombre = nombre;
        // 2.1.2 Asignar duración
        this.duracionHoras = duracionHoras;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Inicializa los atributos con valores vacíos o en cero.
     */
    public ServicioTuristico() {
        // 2.2.1 Valores por defecto
        this.nombre = "";
        this.duracionHoras = 0;
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna el nombre del servicio.
     *
     * @return Nombre del servicio
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * 3.2 Retorna la duración del servicio.
     *
     * @return Duración en horas
     */
    public int getDuracionHoras() {
        return duracionHoras;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece el nombre del servicio.
     *
     * @param nombre Nombre del servicio
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * 4.2 Establece la duración del servicio.
     *
     * @param duracionHoras Duración en horas
     */
    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible del servicio.
     * Las subclases sobrescriben este método con super.toString().
     *
     * @return Cadena con nombre y duración
     */
    @Override
    public String toString() {
        // 5.1.1 Formato base heredable por las subclases
        return "Nombre: " + nombre
             + " | Duracion: " + duracionHoras + " horas";
    }
}
