package ui;

import data.GestorServicios;

/**
 * Clase principal del sistema LlanquihueTourApp - Semana 6.
 *
 * **Punto de entrada del programa. Instancia GestorServicios
 * y llama al método mostrarServicios() para ejecutar y mostrar
 * en consola todos los servicios turísticos creados.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Main {

    /**
     * Método principal que ejecuta el sistema.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        // 1.0 Crear instancia del gestor de servicios
        GestorServicios gestor = new GestorServicios();

        // 1.1 Llamar al método que crea y muestra todos los servicios
        gestor.mostrarServicios();
    }
}
