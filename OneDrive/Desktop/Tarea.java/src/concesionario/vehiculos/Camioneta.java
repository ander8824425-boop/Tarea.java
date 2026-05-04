package concesionario.vehiculos;

/**
 * Subclase de Vehiculo que representa una camioneta.
 */
public class Camioneta extends Vehiculo {

    private double capacidadCarga; // en toneladas

    public Camioneta(String codigo, String marca, int modelo, double kilometraje, double capacidadCarga) {
        super(codigo, marca, "Camioneta", modelo, kilometraje);
        this.capacidadCarga = capacidadCarga;
    }

    // ── Getter / Setter ───────────────────────────────────────────────────────
    public double getCapacidadCarga()               { return capacidadCarga; }
    public void   setCapacidadCarga(double carga)   { this.capacidadCarga = carga; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Carga: %.1f ton", capacidadCarga);
    }
}
