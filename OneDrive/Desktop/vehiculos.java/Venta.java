public class Venta {

    // ── Atributos ─────────────────────────────────────────────────────────────
    private double monto;
    private String codigoVehiculo;
    private String nombre;
    private String apellido;
    private String documento;

    // ── Constructor ───────────────────────────────────────────────────────────
    public Venta(double monto, String codigoVehiculo, String apellido, String nombre, String documento) {
        this.monto          = monto;
        this.codigoVehiculo = codigoVehiculo;
        this.apellido       = apellido;
        this.nombre         = nombre;
        this.documento      = documento;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public double getMonto()          { return monto;          }
    public String getCodigoVehiculo() { return codigoVehiculo; }
    public String getNombre()         { return nombre;         }
    public String getApellido()       { return apellido;       }
    public String getDocumento()      { return documento;      }

    // ── toString ──────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("Comprador: %s %s (Doc: %s)\nVehículo Código: %s | Monto Pagado: $%,.2f",
                nombre, apellido, documento, codigoVehiculo, monto);
    }
}
