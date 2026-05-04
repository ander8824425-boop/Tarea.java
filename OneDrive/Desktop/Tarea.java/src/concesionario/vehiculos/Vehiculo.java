package concesionario.vehiculos;

/**
 * Clase base abstracta que representa un vehículo genérico.
 * Todas las subclases (Auto, Camioneta, Motocicleta) heredan de esta clase.
 */
public abstract class Vehiculo {

    private String codigo;
    private String marca;
    private String tipo;
    private int modelo;       // año de fabricación
    private double kilometraje;

    public Vehiculo(String codigo, String marca, String tipo, int modelo, double kilometraje) {
        this.codigo      = codigo;
        this.marca       = marca;
        this.tipo        = tipo;
        this.modelo      = modelo;
        this.kilometraje = kilometraje;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public String getCodigo()       { return codigo; }
    public String getMarca()        { return marca; }
    public String getTipo()         { return tipo; }
    public int    getModelo()       { return modelo; }
    public double getKilometraje()  { return kilometraje; }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setCodigo(String codigo)           { this.codigo      = codigo; }
    public void setMarca(String marca)             { this.marca       = marca; }
    public void setTipo(String tipo)               { this.tipo        = tipo; }
    public void setModelo(int modelo)              { this.modelo      = modelo; }
    public void setKilometraje(double kilometraje) { this.kilometraje = kilometraje; }

    @Override
    public String toString() {
        return String.format("[%s] %s %s | Año: %d | Km: %.1f",
                codigo, tipo, marca, modelo, kilometraje);
    }
}
