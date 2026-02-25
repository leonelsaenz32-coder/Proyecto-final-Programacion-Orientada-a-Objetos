package biblioteca;

/**
 * Clase Bibliotecario
 * Representa a un bibliotecario dentro del sistema de la biblioteca.
 * Hereda de la clase Persona, por lo que tiene ID y nombre.
 */
public class Bibliotecario extends Persona {

    /**
     * Constructor de la clase Bibliotecario.
     * Llama al constructor de la clase padre (Persona) para inicializar ID y nombre.
     * @param id Identificador único del bibliotecario
     * @param nombre Nombre completo del bibliotecario
     */
    public Bibliotecario(int id, String nombre) {
        super(id, nombre); // Inicializa los atributos de Persona
    }

    /**
     * Método que devuelve el tipo de persona.
     * @return Cadena indicando que es un "Bibliotecario"
     */
    @Override
    public String getTipo() {
        return "Bibliotecario";
    }
}