package biblioteca;

/**
 * Clase Prestamo
 * Representa un préstamo de un libro a un usuario dentro de la biblioteca.
 * Cada préstamo asocia un usuario con un libro específico.
 */
public class Prestamo {

    // Atributos del préstamo
    private Usuario usuario; // Usuario que realiza el préstamo
    private Libro libro;     // Libro que se está prestando

    /**
     * Constructor de la clase Prestamo.
     * Inicializa el usuario y el libro del préstamo.
     * @param usuario Usuario que realiza el préstamo
     * @param libro Libro que se va a prestar
     */
    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
    }

    /**
     * Devuelve el usuario asociado al préstamo.
     * @return Objeto Usuario
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * Devuelve el libro asociado al préstamo.
     * @return Objeto Libro
     */
    public Libro getLibro() {
        return libro;
    }
}