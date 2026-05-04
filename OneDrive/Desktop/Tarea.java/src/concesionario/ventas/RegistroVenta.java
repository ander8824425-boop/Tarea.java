package concesionario.ventas;

/**
 * Representa un registro de venta realizada en el concesionario.
 * Contiene el monto, el código del vehículo vendido y los datos del comprador.
 */
public class RegistroVenta {

    private double    montoVenta;
    private String    codigoVehiculo; // referencia al vehículo vendido
    private Comprador comprador;

    public RegistroVenta(double montoVenta, String codigoVehiculo, Comprador comprador) {
        this.montoVenta      = montoVenta;
        this.codigoVehiculo  = codigoVehiculo;
        this.comprador       = comprador;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public double    getMontoVenta()      { return montoVenta; }
    public String    getCodigoVehiculo()  { return codigoVehiculo; }
    public Comprador getComprador()       { return comprador; }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setMontoVenta(double monto)           { this.montoVenta     = monto; }
    public void setCodigoVehiculo(String codigo)      { this.codigoVehiculo = codigo; }
    public void setComprador(Comprador comprador)     { this.comprador      = comprador; }

    @Override
    public String toString() {
        return String.format(
            "--- Registro de Venta ---\n" +
            "  Vehículo (código): %s\n"  +
            "  Monto:             $%.2f\n" +
            "  Comprador:         %s",
            codigoVehiculo, montoVenta, comprador
        );
    }
}
