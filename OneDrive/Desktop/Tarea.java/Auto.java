/**
 * Representa un automóvil en el concesionario.
 */
public class Auto extends Vehiculo {

    private int numeroPuertas;

    public Auto(String codigo, String marca, int modelo, double kilometraje, int numeroPuertas) {
        super(codigo, marca, "Auto", modelo, kilometraje);
        this.numeroPuertas = numeroPuertas;
    }

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }

    @Override
    public String toString() {
        return super.toString() + " | Puertas: " + numeroPuertas;
    }
}
