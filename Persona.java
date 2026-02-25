package biblioteca;

/**
 * Clase abstracta Persona
 * Representa a una persona dentro del sistema de biblioteca.
 * Sirve como clase base para diferentes tipos de personas (Usuario, Bibliotecario, etc.).
 */
public abstract class Persona {

    // Atributos protegidos para que puedan ser accedidos por clases hijas
    protected int id;        // Identificador único de la persona
    protected String nombre; // Nombre completo de la persona

    /**
     * Constructor de la clase Persona.
     * Inicializa el ID y el nombre de la persona.
     * @param id Identificador único
     * @param nombre Nombre completo
     */
    public Persona(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    /**
     * Devuelve el ID de la persona.
     * @return ID como entero
     */
    public int getId() {
        return id;
    }

    /**
     * Devuelve el nombre de la persona.
     * @return Nombre como String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Método abstracto que debe ser implementado por las clases hijas.
     * Indica el tipo de persona (por ejemplo: "Usuario" o "Bibliotecario").
     * @return Tipo de persona como String
     */
    public abstract String getTipo();
}