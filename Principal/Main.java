package Principal;

public class Main {
        // Atributos privados
    private String nombre;
    private String apellido;
    private int    edad;
    private String telefono;
    private String tipo;   // 'A', 'B', 'C' o null

    // Constructor con todos los datos
    public Main(String nombre, String apellido, int edad, String telefono, String tipo) {
        this.nombre   = nombre;
        this.apellido = apellido;
        this.edad     = edad;
        this.telefono = telefono;
        this.tipo     = tipo;
    }

    // Getters y Setters
    public String getNombre()   { return nombre; }
    public String getApellido() { return apellido; }
    public int    getEdad()     { return edad; }
    public String getTelefono() { return telefono; }
    public String getTipo()     { return tipo; }

}
