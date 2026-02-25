package biblioteca;

import java.util.Scanner;

/**
 * Clase Menu
 * Permite la interacción del usuario con el sistema de biblioteca mediante la consola.
 * Muestra opciones para registrar libros, registrar usuarios, realizar préstamos y generar reportes.
 */
public class Menu {

    private Biblioteca biblioteca; // Referencia al sistema de biblioteca
    private Scanner scanner;       // Scanner para leer la entrada del usuario

    /**
     * Constructor de Menu
     * Inicializa la referencia a la biblioteca y el Scanner.
     * @param biblioteca Objeto Biblioteca para operar sobre libros, usuarios y préstamos
     */
    public Menu(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal y permite al usuario seleccionar opciones.
     * Se ejecuta en un bucle hasta que el usuario elige salir.
     */
    public void mostrarMenu() {

        int opcion = -1; // Variable para almacenar la opción seleccionada

        do {
            try {
                // Mostrar opciones del menú
                System.out.println("\n=== MENU BIBLIOTECA ===");
                System.out.println("1. Registrar libro");
                System.out.println("2. Registrar usuario");
                System.out.println("3. Realizar préstamo");
                System.out.println("4. Mostrar reporte");
                System.out.println("0. Salir");
                System.out.print("Selecciona una opción: ");

                // Leer opción del usuario y convertir a entero
                opcion = Integer.parseInt(scanner.nextLine());

                // Ejecutar acción según la opción
                switch (opcion) {
                    case 1:
                        registrarLibro();   // Registrar un nuevo libro
                        break;
                    case 2:
                        registrarUsuario(); // Registrar un nuevo usuario
                        break;
                    case 3:
                        realizarPrestamo(); // Realizar préstamo de un libro
                        break;
                    case 4:
                        biblioteca.generarReporte(); // Generar reporte de la biblioteca
                        break;
                    case 0:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }

            } catch (NumberFormatException e) {
                // Manejo de errores si el usuario no ingresa un número válido
                System.out.println("ERROR: Debes ingresar un número válido.");
            }

        } while (opcion != 0); // Repetir hasta que el usuario seleccione salir
    }

    /**
     * Método para registrar un libro solicitando datos al usuario.
     * Pide ISBN, título, autor y cantidad de ejemplares.
     */
    private void registrarLibro() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        System.out.print("Cantidad: ");
        int cantidad = Integer.parseInt(scanner.nextLine());

        // Crear un objeto Libro y registrarlo en la biblioteca
        biblioteca.registrarLibro(new Libro(isbn, titulo, autor, cantidad));
    }

    /**
     * Método para registrar un usuario solicitando datos al usuario.
     * Pide ID y nombre del usuario.
     */
    private void registrarUsuario() {
        System.out.print("ID Usuario: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        // Crear un objeto Usuario y registrarlo en la biblioteca
        biblioteca.registrarUsuario(new Usuario(id, nombre));
    }

    /**
     * Método para realizar un préstamo de libro.
     * Solicita ID del usuario y ISBN del libro a prestar.
     */
    private void realizarPrestamo() {
        System.out.print("ID Usuario: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("ISBN del libro: ");
        String isbn = scanner.nextLine();

        // Llamar al método de la biblioteca para realizar el préstamo
        biblioteca.realizarPrestamo(id, isbn);
    }
}