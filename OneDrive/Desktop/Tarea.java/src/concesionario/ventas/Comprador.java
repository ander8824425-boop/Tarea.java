package concesionario.ventas;

/**
 * Representa al comprador de un vehículo.
 */
public class Comprador {

    private String apellido;
    private String nombre;
    private String documento;

    public Comprador(String apellido, String nombre, String documento) {
        this.apellido   = apellido;
        this.nombre     = nombre;
        this.documento  = documento;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public String getApellido()  { return apellido; }
    public String getNombre()    { return nombre; }
    public String getDocumento() { return documento; }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setApellido(String apellido)   { this.apellido  = apellido; }
    public void setNombre(String nombre)       { this.nombre    = nombre; }
    public void setDocumento(String documento) { this.documento = documento; }

    @Override
    public String toString() {
        return String.format("%s, %s (Doc: %s)", apellido, nombre, documento);
    }
}
