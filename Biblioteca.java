package biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase Biblioteca
 * Representa la biblioteca y gestiona libros, usuarios y préstamos.
 */
public class Biblioteca {

    // Listas para almacenar los libros, usuarios y préstamos de la biblioteca
    private List<Libro> libros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();

    /**
     * Registra un libro en la biblioteca.
     * @param libro Objeto de tipo Libro que se agregará a la lista de libros
     */
    public void registrarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro registrado correctamente.");
    }

    /**
     * Registra un usuario en la biblioteca.
     * @param usuario Objeto de tipo Usuario que se agregará a la lista de usuarios
     */
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuario registrado correctamente.");
    }

    /**
     * Realiza un préstamo de libro para un usuario específico.
     * Verifica disponibilidad de libro y límite de préstamos del usuario.
     * @param idUsuario ID del usuario que solicita el préstamo
     * @param isbn ISBN del libro que se desea prestar
     */
    public void realizarPrestamo(int idUsuario, String isbn) {

        // Buscar el usuario y el libro
        Usuario usuario = buscarUsuario(idUsuario);
        Libro libro = buscarLibro(isbn);

        // Validaciones
        if (usuario == null) {
            System.out.println("ERROR: Usuario no encontrado.");
            return;
        }

        if (libro == null) {
            System.out.println("ERROR: Libro no encontrado.");
            return;
        }

        // Limite de préstamos por usuario (máx. 2)
        if (usuario.getPrestamosActivos() >= 2) {
            System.out.println("ERROR: El usuario ya tiene 2 préstamos activos.");
            return;
        }

        // Verificar disponibilidad del libro
        if (libro.getEjemplaresDisponibles() <= 0) {
            System.out.println("ERROR: No hay ejemplares disponibles.");
            return;
        }

        // Crear nuevo préstamo y agregarlo a la lista de préstamos
        Prestamo prestamo = new Prestamo(usuario, libro);
        prestamos.add(prestamo);

        // Actualizar estado del libro y del usuario
        libro.prestar();
        usuario.agregarPrestamo();

        System.out.println("Préstamo realizado con éxito.");
    }

    /**
     * Busca un usuario por su ID.
     * @param id ID del usuario a buscar
     * @return Objeto Usuario si se encuentra, de lo contrario null
     */
    private Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

    /**
     * Busca un libro por su ISBN.
     * @param isbn ISBN del libro a buscar
     * @return Objeto Libro si se encuentra, de lo contrario null
     */
    private Libro buscarLibro(String isbn) {
        for (Libro l : libros) {
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }

    /**
     * Genera un reporte de la biblioteca, mostrando:
     * - Total de libros registrados
     * - Total de usuarios registrados
     * - Total de préstamos activos
     * - Detalle de los libros (ISBN, título y ejemplares disponibles)
     */
    public void generarReporte() {

        System.out.println("\n===== REPORTE BIBLIOTECA =====");
        System.out.println("Total libros registrados: " + libros.size());
        System.out.println("Total usuarios registrados: " + usuarios.size());
        System.out.println("Total préstamos activos: " + prestamos.size());

        System.out.println("\n--- Detalle de libros ---");
        for (Libro l : libros) {
            System.out.println("ISBN: " + l.getIsbn() +
                               " | Título: " + l.getTitulo() +
                               " | Disponibles: " + l.getEjemplaresDisponibles());
        }
    }
}