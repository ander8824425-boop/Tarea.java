package concesionario.vehiculos;

/**
 * Subclase de Vehiculo que representa una motocicleta.
 */
public class Motocicleta extends Vehiculo {

    private int cilindrada; // en cc

    public Motocicleta(String codigo, String marca, int modelo, double kilometraje, int cilindrada) {
        super(codigo, marca, "Motocicleta", modelo, kilometraje);
        this.cilindrada = cilindrada;
    }

    // ── Getter / Setter ───────────────────────────────────────────────────────
    public int  getCilindrada()              { return cilindrada; }
    public void setCilindrada(int cilindrada){ this.cilindrada = cilindrada; }

    @Override
    public String toString() {
        return super.toString() + " | Cilindrada: " + cilindrada + "cc";
    }
}
