package biblioteca;

/**
 * Clase Usuario
 * Representa a un usuario de la biblioteca.
 * Hereda de la clase Persona e implementa la gestión de préstamos activos.
 */
public class Usuario extends Persona {

    // Atributo que indica cuántos préstamos activos tiene el usuario
    private int prestamosActivos;

    /**
     * Constructor de la clase Usuario.
     * Inicializa el ID y el nombre mediante el constructor de Persona.
     * Inicializa la cantidad de préstamos activos en cero.
     * @param id Identificador único del usuario
     * @param nombre Nombre completo del usuario
     */
    public Usuario(int id, String nombre) {
        super(id, nombre);          // Inicializa atributos heredados de Persona
        this.prestamosActivos = 0;  // Inicializa préstamos activos
    }

    /**
     * Devuelve la cantidad de préstamos activos del usuario.
     * @return Número de préstamos activos
     */
    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    /**
     * Incrementa el número de préstamos activos en uno.
     * Se llama cuando el usuario realiza un nuevo préstamo.
     */
    public void agregarPrestamo() {
        prestamosActivos++;
    }

    /**
     * Disminuye el número de préstamos activos en uno.
     * Solo se realiza si el usuario tiene al menos un préstamo activo.
     * Se llama cuando el usuario devuelve un libro.
     */
    public void devolverPrestamo() {
        if (prestamosActivos > 0) {
            prestamosActivos--;
        }
    }

    /**
     * Método que devuelve el tipo de persona.
     * @return Cadena indicando que es un "Usuario"
     */
    @Override
    public String getTipo() {
        return "Usuario";
    }
}