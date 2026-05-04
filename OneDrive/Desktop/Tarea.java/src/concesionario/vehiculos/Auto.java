package concesionario.vehiculos;

/**
 * Subclase de Vehiculo que representa un automóvil.
 */
public class Auto extends Vehiculo {

    private int numeroPuertas;

    public Auto(String codigo, String marca, int modelo, double kilometraje, int numeroPuertas) {
        super(codigo, marca, "Auto", modelo, kilometraje);
        this.numeroPuertas = numeroPuertas;
    }

    // ── Getter / Setter ───────────────────────────────────────────────────────
    public int getNumeroPuertas()              { return numeroPuertas; }
    public void setNumeroPuertas(int puertas)  { this.numeroPuertas = puertas; }

    @Override
    public String toString() {
        return super.toString() + " | Puertas: " + numeroPuertas;
    }
}
