package biblioteca;

/**
 * Clase Libro
 * Representa un libro dentro de la biblioteca.
 * Contiene información básica como ISBN, título, autor y cantidad de ejemplares disponibles.
 */
public class Libro {

    // Atributos del libro
    private String isbn;                // Identificador único del libro
    private String titulo;              // Título del libro
    private String autor;               // Autor del libro
    private int ejemplaresDisponibles;  // Número de ejemplares disponibles para préstamo

    /**
     * Constructor de la clase Libro.
     * Inicializa los atributos del libro.
     * @param isbn Código ISBN del libro
     * @param titulo Título del libro
     * @param autor Autor del libro
     * @param cantidad Número inicial de ejemplares disponibles (no puede ser negativo)
     */
    public Libro(String isbn, String titulo, String autor, int cantidad) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplaresDisponibles = Math.max(0, cantidad); // Asegura que no sea negativo
    }

    /**
     * Devuelve el ISBN del libro.
     * @return ISBN como String
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Devuelve el título del libro.
     * @return Título como String
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Devuelve la cantidad de ejemplares disponibles para préstamo.
     * @return Número de ejemplares disponibles
     */
    public int getEjemplaresDisponibles() {
        return ejemplaresDisponibles;
    }

    /**
     * Disminuye en uno la cantidad de ejemplares disponibles al prestar el libro.
     * Solo se realiza si hay ejemplares disponibles.
     */
    public void prestar() {
        if (ejemplaresDisponibles > 0) {
            ejemplaresDisponibles--;
        }
    }

    /**
     * Incrementa en uno la cantidad de ejemplares disponibles al devolver el libro.
     */
    public void devolver() {
        ejemplaresDisponibles++;
    }
}