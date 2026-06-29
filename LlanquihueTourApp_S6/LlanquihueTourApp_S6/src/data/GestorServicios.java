package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

/**
 * Clase encargada de crear instancias de prueba de los distintos
 * servicios turísticos de Llanquihue Tour.
 *
 * **Crea al menos dos objetos de cada subclase (RutaGastronomica,
 * PaseoLacustre, ExcursionCultural) y los muestra por consola
 * utilizando toString(). No utiliza colecciones ni instanceof.**
 *
 * @author Nicolás Vargas
 * 
 */
public class GestorServicios {

    // =========================================================
    // 1.0 Método para crear y mostrar instancias de prueba
    // =========================================================

    /**
     * 1.1 Crea dos instancias de cada subclase de ServicioTuristico
     * y las imprime por consola usando toString().
     */
    public void mostrarServicios() {

        System.out.println("==============================================");
        System.out.println("   CATALOGO DE SERVICIOS - LLANQUIHUE TOUR   ");
        System.out.println("==============================================\n");

        // ======================================================
        // 2.0 Crear instancias de RutaGastronomica
        // ======================================================
        System.out.println("--- RUTAS GASTRONOMICAS ---");

        // 2.1 Objeto 1: constructor CON parámetros
        RutaGastronomica ruta1 = new RutaGastronomica(
            "Ruta del Queso y la Cerveza Artesanal", // 2.1.1 Nombre
            4,                                        // 2.1.2 Duración en horas
            5                                         // 2.1.3 Número de paradas
        );

        // 2.2 Objeto 2: constructor SIN parámetros + setters
        RutaGastronomica ruta2 = new RutaGastronomica();
        // 2.2.1 Asignar datos con setters
        ruta2.setNombre("Sabores de Frutillar");
        ruta2.setDuracionHoras(3);
        ruta2.setNumeroDeParadas(4);

        // 2.3 Mostrar las rutas por consola
        System.out.println(ruta1);
        System.out.println(ruta2);

        // ======================================================
        // 3.0 Crear instancias de PaseoLacustre
        // ======================================================
        System.out.println("\n--- PASEOS LACUSTRES ---");

        // 3.1 Objeto 1: constructor CON parámetros
        PaseoLacustre paseo1 = new PaseoLacustre(
            "Paseo Lago Llanquihue",  // 3.1.1 Nombre
            2,                         // 3.1.2 Duración en horas
            "Lancha a Motor"           // 3.1.3 Tipo de embarcación
        );

        // 3.2 Objeto 2: constructor SIN parámetros + setters
        PaseoLacustre paseo2 = new PaseoLacustre();
        // 3.2.1 Asignar datos con setters
        paseo2.setNombre("Recorrido Isla Huar");
        paseo2.setDuracionHoras(3);
        paseo2.setTipoEmbarcacion("Bote de Remos");

        // 3.3 Mostrar los paseos por consola
        System.out.println(paseo1);
        System.out.println(paseo2);

        // ======================================================
        // 4.0 Crear instancias de ExcursionCultural
        // ======================================================
        System.out.println("\n--- EXCURSIONES CULTURALES ---");

        // 4.1 Objeto 1: constructor CON parámetros
        ExcursionCultural excursion1 = new ExcursionCultural(
            "Historia de Llanquihue",  // 4.1.1 Nombre
            5,                          // 4.1.2 Duración en horas
            "Museo Municipal"           // 4.1.3 Lugar histórico
        );

        // 4.2 Objeto 2: constructor SIN parámetros + setters
        ExcursionCultural excursion2 = new ExcursionCultural();
        // 4.2.1 Asignar datos con setters
        excursion2.setNombre("Raices Coloniales de Puerto Octay");
        excursion2.setDuracionHoras(6);
        excursion2.setLugarHistorico("Casco Historico Puerto Octay");

        // 4.3 Mostrar las excursiones por consola
        System.out.println(excursion1);
        System.out.println(excursion2);

        System.out.println("\n==============================================");
        System.out.println("   FIN DEL CATALOGO                          ");
        System.out.println("==============================================");
    }
}
