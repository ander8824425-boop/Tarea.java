/**
 * Representa una camioneta en el concesionario.
 */
public class Camioneta extends Vehiculo {

    private double capacidadCarga; // en toneladas

    public Camioneta(String codigo, String marca, int modelo, double kilometraje, double capacidadCarga) {
        super(codigo, marca, "Camioneta", modelo, kilometraje);
        this.capacidadCarga = capacidadCarga;
    }

    public double getCapacidadCarga() { return capacidadCarga; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Carga: %.1f ton", capacidadCarga);
    }
}
