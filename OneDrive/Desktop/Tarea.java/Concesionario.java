import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona el inventario de vehículos y el registro de ventas del concesionario.
 */
public class Concesionario {

    private String nombre;
    private List<Vehiculo> inventario;
    private List<RegistroVenta> ventas;

    public Concesionario(String nombre) {
        this.nombre = nombre;
        this.inventario = new ArrayList<>();
        this.ventas = new ArrayList<>();
    }

    // ── Inventario ──────────────────────────────────────────────────────────

    /** Agrega un vehículo al inventario. */
    public void agregarVehiculo(Vehiculo v) {
        inventario.add(v);
        System.out.println("Vehículo agregado: " + v);
    }

    /** Busca un vehículo por su código. Retorna null si no existe. */
    public Vehiculo buscarVehiculo(String codigo) {
        for (Vehiculo v : inventario) {
            if (v.getCodigo().equalsIgnoreCase(codigo)) {
                return v;
            }
        }
        return null;
    }

    /** Elimina un vehículo del inventario por código. */
    public boolean eliminarVehiculo(String codigo) {
        Vehiculo v = buscarVehiculo(codigo);
        if (v != null) {
            inventario.remove(v);
            return true;
        }
        return false;
    }

    /** Muestra todos los vehículos disponibles en el inventario. */
    public void mostrarInventario() {
        System.out.println("\n=== Inventario de " + nombre + " ===");
        if (inventario.isEmpty()) {
            System.out.println("  (sin vehículos disponibles)");
        } else {
            for (Vehiculo v : inventario) {
                System.out.println("  " + v);
            }
        }
    }

    // ── Ventas ───────────────────────────────────────────────────────────────

    /**
     * Registra una venta. El vehículo se retira del inventario al venderse.
     *
     * @param codigoVehiculo código del vehículo a vender
     * @param monto          precio de venta
     * @param comprador      datos del comprador
     * @return true si la venta se realizó, false si el vehículo no existe
     */
    public boolean registrarVenta(String codigoVehiculo, double monto, Comprador comprador) {
        Vehiculo v = buscarVehiculo(codigoVehiculo);
        if (v == null) {
            System.out.println("Error: no se encontró el vehículo con código " + codigoVehiculo);
            return false;
        }

        RegistroVenta registro = new RegistroVenta(monto, codigoVehiculo, comprador);
        ventas.add(registro);
        eliminarVehiculo(codigoVehiculo); // el vehículo ya no está disponible
        System.out.println("Venta registrada exitosamente.");
        System.out.println(registro);
        return true;
    }

    /** Muestra todos los registros de ventas. */
    public void mostrarVentas() {
        System.out.println("\n=== Registro de Ventas de " + nombre + " ===");
        if (ventas.isEmpty()) {
            System.out.println("  (sin ventas registradas)");
        } else {
            for (RegistroVenta r : ventas) {
                System.out.println(r);
            }
            System.out.printf("  Total recaudado: $%.2f%n", calcularTotalVentas());
        }
    }

    /** Calcula el monto total de todas las ventas. */
    public double calcularTotalVentas() {
        double total = 0;
        for (RegistroVenta r : ventas) {
            total += r.getMontoVenta();
        }
        return total;
    }

    // Getters
    public String getNombre() { return nombre; }
    public List<Vehiculo> getInventario() { return inventario; }
    public List<RegistroVenta> getVentas() { return ventas; }
}
