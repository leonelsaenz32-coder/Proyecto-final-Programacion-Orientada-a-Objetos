package biblioteca;

/**
 * Clase Main
 * Punto de entrada del programa de gestión de biblioteca.
 * Crea la biblioteca y muestra el menú principal para interactuar con el sistema.
 */
public class Main {

    /**
     * Método main
     * Inicia la ejecución del programa.
     * @param args Argumentos de línea de comandos (no utilizados en este programa)
     */
    public static void main(String[] args) {

        // Crear una instancia de Biblioteca
        Biblioteca biblioteca = new Biblioteca();

        // Crear el menú, pasando la biblioteca para que pueda interactuar con los libros, usuarios y préstamos
        Menu menu = new Menu(biblioteca);

        // Mostrar el menú principal y permitir al usuario realizar acciones
        menu.mostrarMenu();
    }
}